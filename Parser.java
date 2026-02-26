import java.util.ArrayDeque;
import java.util.Deque;

public class Parser {
    private Deque<String> tagDeque = new ArrayDeque<>();
    private int maxDepth = 0;
    private String deepestString = "";

    public boolean analyzeLine(String rawLine) {

        String line = rawLine.trim();

        if (line.isEmpty()) {
            return true;
        }

        if (isClosingTag(line)) {
            String tag = line.substring("</".length(), line.length() - 1);

            tag = tag.toLowerCase();

            if (tag.isEmpty() || tagDeque.isEmpty() || !(tag.equals(tagDeque.peek()))) {
                return false;
            }

            tagDeque.pop();

        } else if (isOpeningTag(line)) {
            String tag = line.substring("<".length(), line.length() - 1);
            
            if (tag.isEmpty()) {
                return false;
            }

            tag = tag.toLowerCase();

            tagDeque.push(tag);

        } else {
            if (tagDeque.size() > maxDepth) {
                maxDepth = tagDeque.size();
                deepestString = line;
            }
        }

        return true;
    }

    public String getDeepestString() {
        return deepestString;
    }

    public boolean areAllTagsClosed() {
        return tagDeque.isEmpty();
    }

    private boolean isClosingTag(String line) {
        return line.startsWith("</") && line.endsWith(">");
    }

    private boolean isOpeningTag(String line) {
        return line.startsWith("<") && line.endsWith(">");
    }
}
