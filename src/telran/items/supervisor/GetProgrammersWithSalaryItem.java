package telran.items.supervisor;

import telran.employees.service.IProgrammer;
import telran.employees.utils.Config;
import telran.items.CompanyItem;
import telran.view.InputOutput;

public class GetProgrammersWithSalaryItem extends CompanyItem {

	public GetProgrammersWithSalaryItem(InputOutput io, IProgrammer company) {
        super(io, company);
    }

    @Override
    public String displayedName() {
        return "List programmers by salary range";
    }

    @Override
    public void perform() {
        Integer from = io.inputInteger("Salary from", Config.MIN_SALARY, Config.MAX_SALARY);
        if (from == null) return;

        Integer to = io.inputInteger("Salary to", Config.MIN_SALARY, Config.MAX_SALARY);
        if (to == null) return;

        company.getProgrammersWithSalaries(from, to).forEach(io::outputLine);
    }
}
