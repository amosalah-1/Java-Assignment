class Lecturer {
    protected String name;
    protected double basicSalary;

    public Lecturer(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double getAllowance() {
        return 10000;
    }

    public double getTotalPay() {
        return basicSalary + getAllowance();
    }
}

class Professor extends Lecturer {
    private final double researchAllowance = 25000;

    public Professor(String name, double basicSalary) {
        super(name, basicSalary);
    }

    @Override
    public double getAllowance() {
        return researchAllowance;
    }
}

class Payroll {
    // This payroll method remains unchanged.
    public void process(Lecturer lecturer) {
        System.out.println("Name: " + lecturer.name);
        System.out.println("Total Pay: KSh "
                + lecturer.getTotalPay());
    }
}

public class ProfessorPayroll {
    public static void main(String[] args) {
        Professor professor =
                new Professor("Peter", 80000);

        Payroll payroll = new Payroll();

        // Professor can be processed as a Lecturer.
        payroll.process(professor);
    }
}
