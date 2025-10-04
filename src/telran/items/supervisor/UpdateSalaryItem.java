package telran.items.supervisor;



import telran.employees.service.IProgrammer;
import telran.employees.utils.Config;
import telran.items.CompanyItem;
import telran.view.InputOutput;

public class UpdateSalaryItem extends CompanyItem {

	public UpdateSalaryItem(InputOutput io, IProgrammer company) {
        super(io, company);
    }

    @Override
    public String displayedName() {
        return "Update salary";
    }

    @Override
    public void perform() {
        Integer id = getAndCheckExistsProgrammerId();
        if (id == null) return;

        Integer salary = io.inputInteger("Enter new salary", Config.MIN_SALARY, Config.MAX_SALARY);
        if (salary == null) return;

        boolean ok = company.updateSalary(id, salary);
        io.outputLine(ok ? "Salary updated" : "Failed to update");
    }

}
