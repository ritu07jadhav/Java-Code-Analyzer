package myLearning;

public class SelfLearningLogic {

    public static String explainLine(String line) {
        line = line.trim();

        if (line.contains("int ")) return explainInt(line);
        if (line.contains("String ")) return explainString(line);
        if (line.contains("double ") || line.contains("float ") || line.contains("long ")) return explainDFL(line);
        if (line.contains("boolean ")) return explainBoolean(line);
        if (line.contains("char ")) return explainChar(line);
        if (line.contains("System.out.println")) return explainPrint(line);
        if (line.contains("if(") || line.contains("if (")) return explainIf(line);
        if (line.contains("else if")) return explainElseIf(line);
        if (line.contains("else")) return "Handles the case when previous conditions are false.";
        if (line.contains("for(") || line.contains("for (")) return explainForLoop(line);
        if (line.contains("while(") || line.contains("while (")) return explainWhileLoop(line);
        if (line.contains("do {")) return "This is the start of a DO-WHILE loop.";
        if (line.contains("return")) return "Returns a value from a method.";
        if (line.contains("public ")) return "Declares something as publicly accessible.";
        if (line.contains("private ")) return "Declares something as accessible only within the class.";
        if (line.contains("protected ")) return "Declares something as accessible to subclasses or package.";
        if (line.contains("static ")) return "Means the method or variable belongs to the class.";
        if (line.contains("void ")) return "Indicates the method returns nothing.";
        if (line.contains("class ")) return "Defines a new class.";
        if (line.contains("new ")) return "Creates a new object.";
        if (line.contains("import ")) return "Imports external packages.";
        if (line.contains("package ")) return "Defines the package this class belongs to.";

        return "Line not recognized — might be advanced or custom code.";
    }

    static String explainInt(String line) {
        String[] parts = line.replace(";", "").split("=");
        if (parts.length == 2) {
            String var = parts[0].replace("int", "").trim();
            String val = parts[1].trim();
            return "Declares an integer variable " + var + " with value " + val + ".";
        }
        return "Declares an integer variable.";
    }

    static String explainString(String line) {
        String[] parts = line.replace(";", "").split("=");
        if (parts.length == 2) {
            String var = parts[0].replace("String", "").trim();
            String val = parts[1].trim();
            return "Declares a string variable '" + var + "' with value \"" + val + "\".";
        }
        return "Declares a string variable.";
    }

    static String explainDFL(String line) {
        String[] parts = line.replace(";", "").split("=");
        if (parts.length == 2) {
            String left = parts[0].trim();
            String right = parts[1].trim();
            String[] leftParts = left.split(" ");
            if (leftParts.length == 2) {
                return "Data type is " + leftParts[0] + ", variable name is '" + leftParts[1] + "', value is " + right + ".";
            }
        }
        return "Invalid DFL (double/float/long) declaration.";
    }

    static String explainBoolean(String line) {
        String[] parts = line.replace(";", "").split("=");
        if (parts.length == 2) {
            String var = parts[0].replace("boolean", "").trim();
            String val = parts[1].trim();
            return "Declares a boolean variable " + var + " with value " + val + ".";
        }
        return "Declares a boolean variable.";
    }

    static String explainChar(String line) {
        String[] parts = line.replace(";", "").split("=");
        if (parts.length == 2) {
            String var = parts[0].replace("char", "").trim();
            String val = parts[1].trim();
            return "Declares a char variable '" + var + "' with value '" + val + "'.";
        }
        return "Declares a char variable.";
    }

    static String explainPrint(String line) {
        String content = line.replace("System.out.println(", "").replace(");", "").trim();
        return "Prints the value of: " + content;
    }

    static String explainIf(String line) {
        int start = line.indexOf('(');
        int end = line.indexOf(')');
        if (start != -1 && end != -1 && end > start) {
            String condition = line.substring(start + 1, end).trim();
            return "Starts an IF condition. Condition: " + condition;
        }
        return "Starts an IF condition.";
    }

    static String explainElseIf(String line) {
        int start = line.indexOf('(');
        int end = line.indexOf(')');
        if (start != -1 && end != -1 && end > start) {
            String condition = line.substring(start + 1, end).trim();
            return "Starts an ELSE IF condition. Condition: " + condition;
        }
        return "Starts an ELSE IF condition.";
    }

    static String explainForLoop(String line) {
        line = line.replace("for", "").replace("(", "").replace(")", "").trim();
        String[] parts = line.split(";");
        if (parts.length == 3) {
            return "FOR loop:\n  Initialization: " + parts[0].trim() + "\n  Condition: " + parts[1].trim() + "\n  Update: " + parts[2].trim();
        }
        return "Invalid FOR loop format.";
    }

    static String explainWhileLoop(String line) {
        line = line.replace("while", "").replace("(", "").replace(")", "").trim();
        return "WHILE loop with condition: " + line;
    }
}
