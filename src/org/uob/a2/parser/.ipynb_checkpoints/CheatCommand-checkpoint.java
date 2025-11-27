public class CheatCommand{
    public CheatCommand(list<String> words){
        super(words);
    }

    public String execute(Context ctx){
        return "Activated cheat command - Adding resources and credits!";
    }
}