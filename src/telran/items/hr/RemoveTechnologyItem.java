package telran.items.hr;

import telran.employees.service.IProgrammer;
import telran.items.CompanyItem;
import telran.view.InputOutput;

public class RemoveTechnologyItem extends CompanyItem {
	public RemoveTechnologyItem(InputOutput io, IProgrammer company) {
        super(io, company);
    }

    @Override
    public String displayedName() {
        return "Remove technology from programmer";
    }

    @Override
    public void perform() {
        Integer id = getAndCheckExistsProgrammerId();
        if (id == null) return;

        String tech = io.inputString("Enter technology");
        if (tech == null || tech.isBlank()) return;

        boolean ok = company.removeTechnology(id, tech.trim());
        io.outputLine(ok ? "Technology removed" : "Not found / failed");
    }

}
