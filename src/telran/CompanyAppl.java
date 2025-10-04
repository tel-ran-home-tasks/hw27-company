package telran;



import telran.employees.service.IProgrammer;
import telran.employees.service.ProgrammerMap;
import telran.employees.utils.Config;
import telran.items.SaveAndExitItem;
import telran.items.staff.GetProgrammerDataItem;
import telran.items.staff.GetProgrammersWithTechnologyItem;
import telran.items.supervisor.GetProgrammersWithSalaryItem;
import telran.items.supervisor.UpdateSalaryItem;
import telran.view.ConsoleInputOutput;
import telran.view.ExitItem;
import telran.view.InputOutput;
import telran.view.Item;
import telran.view.ItemWithSubmenu;
import telran.view.Menu;

public class CompanyAppl {
	static IProgrammer company;
	static InputOutput io;

	public static void main(String[] args) {
		company = ProgrammerMap.restoreFromFile(Config.FILE_NAME);
		io = new ConsoleInputOutput();
		
		Menu menu = new Menu(getMainMenuItems(), io);
		menu.runMenu();
	}

	private static Item[] getMainMenuItems() {
		Item[] items = {
			new ItemWithSubmenu("Staff", getStaffMenuItems(), io),
			new ItemWithSubmenu("HR", getHRMenuItems(), io),
			new ItemWithSubmenu("Supervisor", getSupervisorMenuItems(), io),
			new SaveAndExitItem(io, company),
			new ExitItem()
		};
		return items;
	}
	private static Item[] getSupervisorMenuItems() {
	    return new Item[] {
	        new UpdateSalaryItem(io, company),
	        new GetProgrammersWithSalaryItem(io, company),
	        new ExitItem()
	    };
	}

	private static Item[] getHRMenuItems() {
		Item[] items = {
				new telran.items.hr.AddProgrammerItem(io, company),
				new telran.items.hr.RemoveProgrammerItem(io, company),
		        new telran.items.hr.AddTechnologyItem(io, company),
		        new telran.items.hr.RemoveTechnologyItem(io, company),
		        new telran.items.hr.ConvertTechMapItem(io, company),
				new ExitItem()
		};
		return items;
	}

	private static Item[] getStaffMenuItems() {
		Item[] items = {
			new GetProgrammerDataItem(io, company),
			new GetProgrammersWithTechnologyItem(io, company),
			new ExitItem()
		};
		return items;
	}

}
