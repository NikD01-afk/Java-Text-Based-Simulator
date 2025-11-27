public class TickCommand{

    public TickCommand(){
        super(words);
    }

    public String execute(Context ctx){
        return "Simulation Ticked by 1";
    }
}