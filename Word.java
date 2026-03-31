public class Word {
    private String word;
    private String hint1;
    private String hint2;


    public Word(String word, String hint1, String hint2) {
        this.word = word;
        this.hint1 = hint1;
        this.hint2 = hint2;

    }

    public String getWord(){
        return word;
    }

    public String getHint1(){
        return hint1;
    }
    public String getHint2(){
        return hint2;
    }

}