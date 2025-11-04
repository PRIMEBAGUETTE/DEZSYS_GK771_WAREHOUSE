package rest.warehouse;

import org.springframework.stereotype.Service;
import rest.model.WarehouseData;

import java.util.ArrayList;
import java.util.List;

@Service
public class WarehouseService {
    WarehouseSimulation simulation = new WarehouseSimulation();
	
	public String getGreetings( String inModule ) {
        return "Greetings from " + inModule;
    }

    public WarehouseData getWarehouseData( String inID ) {
    	
    	WarehouseSimulation simulation = new WarehouseSimulation();
        return simulation.getData( inID );
        
    }

    public List<WarehouseData> getAllWarehouseData() {
        List<WarehouseData> warehouseList = new ArrayList<>();
        warehouseList.add(simulation.getData("1"));
        warehouseList.add(simulation.getData("2"));
        warehouseList.add(simulation.getData("3"));
        warehouseList.add(simulation.getData("4"));
        return warehouseList;
    }
}