import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Rewrites the "Recent activity" section of the profile README with the
 * repositories that received the latest pushes.
 *
 * Run with: java .github/scripts/UpdateReadme.java  (Java 25+, no dependencies)
 */

static final String USER = "GardViktor";
static final Set<String> SKIP = Set.of("GardViktor", "commits");
static final int LIMIT = 4;
static final Path README = Path.of("README.md");
static final String START = "<!-- RECENT:START -->";
static final String END = "<!-- RECENT:END -->";

void main() throws Exception {
    List<Map<String, Object>> repos = fetchRepos();

    var table = new StringBuilder("| Repository | Description | Language | Last push |\n|---|---|---|---|\n");
    repos.stream()
            .filter(r -> !isTrue(r.get("fork")) && !isTrue(r.get("archived")))
            .filter(r -> !SKIP.contains((String) r.get("name")))
            .limit(LIMIT)
            .forEach(r -> table.append("| [%s](%s) | %s | %s | %s |\n".formatted(
                    r.get("name"),
                    r.get("html_url"),
                    cell((String) r.get("description")),
                    cell((String) r.get("language")),
                    relative((String) r.get("pushed_at")))));

    String readme = Files.readString(README);
    int start = readme.indexOf(START);
    int end = readme.indexOf(END);
    if (start < 0 || end < start) {
        throw new IllegalStateException("Markers " + START + " / " + END + " not found in README.md");
    }
    String updated = readme.substring(0, start + START.length()) + "\n" + table + readme.substring(end);

    if (updated.equals(readme)) {
        IO.println("README already up to date.");
    } else {
        Files.writeString(README, updated);
        IO.println("README updated:\n" + table);
    }
}

@SuppressWarnings("unchecked")
List<Map<String, Object>> fetchRepos() throws Exception {
    var request = HttpRequest.newBuilder(URI.create(
                    "https://api.github.com/users/" + USER + "/repos?sort=pushed&per_page=30"))
            .header("Accept", "application/vnd.github+json")
            .header("User-Agent", "profile-readme-updater");
    String token = System.getenv("GITHUB_TOKEN");
    if (token != null && !token.isBlank()) {
        request.header("Authorization", "Bearer " + token);
    }

    try (var client = HttpClient.newHttpClient()) {
        var response = client.send(request.build(), HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new IllegalStateException("GitHub API returned " + response.statusCode() + ": " + response.body());
        }
        return (List<Map<String, Object>>) new Json(response.body()).parse();
    }
}

boolean isTrue(Object value) {
    return Boolean.TRUE.equals(value);
}

String cell(String text) {
    if (text == null || text.isBlank()) return "—";
    return text.replace("|", "\\|").replace("\n", " ").strip();
}

String relative(String isoDate) {
    LocalDate pushed = OffsetDateTime.parse(isoDate).withOffsetSameInstant(ZoneOffset.UTC).toLocalDate();
    long days = ChronoUnit.DAYS.between(pushed, LocalDate.now(ZoneOffset.UTC));
    if (days <= 0) return "today";
    if (days == 1) return "yesterday";
    if (days < 30) return days + " days ago";
    return pushed.toString();
}

/** Minimal JSON parser: enough for the GitHub REST API, no external libraries. */
static final class Json {
    private final String src;
    private int pos;

    Json(String src) {
        this.src = src;
    }

    Object parse() {
        skipWhitespace();
        return switch (src.charAt(pos)) {
            case '{' -> object();
            case '[' -> array();
            case '"' -> string();
            case 't' -> literal("true", Boolean.TRUE);
            case 'f' -> literal("false", Boolean.FALSE);
            case 'n' -> literal("null", null);
            default -> number();
        };
    }

    private Map<String, Object> object() {
        var map = new LinkedHashMap<String, Object>();
        pos++; // {
        skipWhitespace();
        if (src.charAt(pos) == '}') { pos++; return map; }
        while (true) {
            skipWhitespace();
            String key = string();
            skipWhitespace();
            expect(':');
            map.put(key, parse());
            skipWhitespace();
            if (src.charAt(pos++) == '}') return map; // otherwise it was ','
        }
    }

    private List<Object> array() {
        var list = new ArrayList<>();
        pos++; // [
        skipWhitespace();
        if (src.charAt(pos) == ']') { pos++; return list; }
        while (true) {
            list.add(parse());
            skipWhitespace();
            if (src.charAt(pos++) == ']') return list; // otherwise it was ','
        }
    }

    private String string() {
        expect('"');
        var out = new StringBuilder();
        while (true) {
            char c = src.charAt(pos++);
            if (c == '"') return out.toString();
            if (c != '\\') { out.append(c); continue; }
            char escaped = src.charAt(pos++);
            switch (escaped) {
                case 'n' -> out.append('\n');
                case 't' -> out.append('\t');
                case 'r' -> out.append('\r');
                case 'b' -> out.append('\b');
                case 'f' -> out.append('\f');
                case 'u' -> {
                    out.append((char) Integer.parseInt(src.substring(pos, pos + 4), 16));
                    pos += 4;
                }
                default -> out.append(escaped); // \" \\ \/
            }
        }
    }

    private Object number() {
        int begin = pos;
        while (pos < src.length() && "+-0123456789.eE".indexOf(src.charAt(pos)) >= 0) pos++;
        return Double.parseDouble(src.substring(begin, pos));
    }

    private Object literal(String word, Object value) {
        if (!src.startsWith(word, pos)) throw new IllegalStateException("Invalid JSON at " + pos);
        pos += word.length();
        return value;
    }

    private void expect(char c) {
        if (src.charAt(pos++) != c) throw new IllegalStateException("Expected '" + c + "' at " + (pos - 1));
    }

    private void skipWhitespace() {
        while (pos < src.length() && Character.isWhitespace(src.charAt(pos))) pos++;
    }
}
