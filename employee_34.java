import javax.xml.xpath.XPathEvaluationResult;

abstract class EMployee{
    public String name;
    public String id;
    public String department;

    abstract double calculatePay();
}

class FullTimeEmployee extends EMployee{
    double fixedSalary;
    FullTimeEmployee(double fixedSalary){
        this.fixedSalary = fixedSalary;
    }
    @Override
    double calculatePay(){
        return fixedSalary;
    }
}

class PartTimeEmployee extends EMployee{
    double hourlyRate;
    int hoursWorked;
    PartTimeEmployee(double hourlyRate, int hoursWorked){
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    double calculatePay(){
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends EMployee{
    String projectName;
    double contractAmount;
    ContractEmployee(String projectName, double contractAmount){
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }
    @Override
    double calculatePay(){
        return contractAmount;
    }
}

public class employee_34 {
    public static void main(String[] args) {
        FullTimeEmployee jonh = new FullTimeEmployee(2345.67);
        PartTimeEmployee tia = new PartTimeEmployee(30, 18);
        ContractEmployee ann = new ContractEmployee("Slack", 6000);
        System.out.println(jonh.calculatePay());
        System.out.println(tia.calculatePay());
        System.out.println(ann.calculatePay());

    }
}
