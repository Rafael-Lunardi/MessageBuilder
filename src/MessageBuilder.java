public class MessageBuilder {
    private String message;
    private int numWords;
    private String abbreviation;

    public MessageBuilder(String startingWord) {
        abbreviation = "";
        message = "";
        String nextWord = startingWord;

        while (nextWord != null) {
            abbreviation = abbreviation + nextWord.substring(0,1);
            message = message + nextWord + " ";
            nextWord = getNextWord(nextWord);
            numWords++;

        }
        message = message.substring(0,message.length()-1);
    }

    public String getNextWord(String s) {
        // CODE FOR THIS METHOD WAS NOT SHOWN IN FRQ, BUT IT WAS ADDED HERE TO ENABLE TESTING
        String[] tests = {"The", "book", "on", "the", "table", null, "good", "morning", "sunshine", null, "a", "b", "c", "d", "e", "f", "g", "h", null, "nice", "job", null, "yikes", null, "As", "soon", "as", "possible", null};
        for (int i = 0; i < tests.length; i++) {
            if (tests[i] != null) {
                if (tests[i].equals(s)) {
                    return tests[i + 1];
                }
            }
        }
        return null;
    }


    public String getAbbreviation() { /* to be implemented in part (b) */
        return abbreviation;
    }

    public String getMessage() {
        return message;
    }


    public int getNumWords() {
        return numWords;
    }

}




