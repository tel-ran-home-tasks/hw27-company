package telran.items.hr;

import telran.employees.service.IProgrammer;
import telran.items.CompanyItem;
import telran.view.InputOutput;

public class AddTechnologyItem extends CompanyItem {

	public AddTechnologyItem(InputOutput io, IProgrammer company) {
        super(io, company);
    }

    @Override
    public String displayedName() {
        return "Add technology to programmer";
    }

    @Override
    public void perform() {
        Integer id = getAndCheckExistsProgrammerId();
        if (id == null) return;

        String tech = io.inputString("Enter technology");
        if (tech == null || tech.isBlank()) return;

        boolean ok = company.addNewTechnology(id, tech.trim());
        io.outputLine(ok ? "Technology added" : "Failed to add (maybe already exists)");
    }

}
