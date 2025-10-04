package telran.items.hr;

import java.util.Map;
import java.util.Set;

import telran.employees.dto.Programmer;
import telran.employees.service.IProgrammer;
import telran.items.CompanyItem;
import telran.view.InputOutput;

public class ConvertTechMapItem extends CompanyItem {

	public ConvertTechMapItem(InputOutput io, IProgrammer company) {
        super(io, company);
    }

    @Override
    public String displayedName() {
        return "Convert to map: technology -> programmers";
    }

    @Override
    public void perform() {
        Map<String, Set<Programmer>> map = company.convertBaseMapToTechProgrammersMap();
        if (map.isEmpty()) {
            io.outputLine("No data");
            return;
        }
        map.forEach((tech, set) -> io.outputLine(tech + " -> " + set));
    }

}
