import java.io.IOException;

class Main{
    static void main() {

    }

    public static int divide(int divisor,int dividend){
        int sol=1;
        try{
            sol = dividend/divisor;
        }catch (ArithmeticException e){
            System.out.println("Dividing by zero");
            System.out.println(e);
        }

        return sol;
    }

    public static boolean checkId(int id){
        boolean response=true;

        if(id<0){
            throw new IllegalArgumentException("Id cant be less than 0");
        }

        return response;

    }

    public static void findById(int id){
        boolean emp=true;

        if(!emp){
            throw new EmployeeNotFoundException("Employee not found");
        }
    }

    public static void FileReader(String filename) throws IOException {

    }
}