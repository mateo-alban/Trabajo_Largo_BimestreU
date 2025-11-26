package ejemplos_cap7;

public class TruthTables{
    public static void main(String[] args){
        AndGate andGate = new AndGate();
        OrGate orGate = new OrGate();
        NotGate notGate = new NotGate();
        
        // output the column headings for the AND gate truth table
        System.out.println("Truth table for AND gate");
        System.out.println("\t(){t1}");
        // output the truth table for the AND gate
        System.out.println("0){t" + andGate.getOutput(0,0) + "\t" +
        andGate.getOutput(0,1));
        System.out.println("\t" + andGate.getOutput(1,0) + "\t" +
        andGate.getOutput(1,1));
        
        // output the column headings for the OR gate truth table
        System.out.println("Truth table for OR gate");
        System.out.println("\t(){t1}");
        // output the truth table for the OR gate
        System.out.println("0){t" + orGate.getOutput(0,0) + "\t" +
        orGate.getOutput(0,1));
        System.out.println("\t" + orGate.getOutput(1,0) + "\t" +
        orGate.getOutput(1,1));
        
        // output the column headings for the NOT gate truth table
        System.out.println("Truth table for NOT gate");
        System.out.println("\t(){t1}");
        // output the truth table for the NOT gate
        System.out.println("\t" + notGate.getOutput(0) + "\t" +
        notGate.getOutput(1));
    }
}