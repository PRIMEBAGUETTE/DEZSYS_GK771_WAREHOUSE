package rest.warehouse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.MediaType;

import rest.warehouse.WarehouseService;
import rest.model.WarehouseData;

import java.util.ArrayList;
import java.util.List;

@RestController
public class WarehouseController {

    @Autowired
    private WarehouseService service;
	
    @RequestMapping("/")
    public String warehouseMain() {
    	String mainPage = "This is the warehouse application! (DEZSYS_WAREHOUSE_REST)<br/><br/>" +
                "Linz Bahnhof: <a href='http://localhost:8080/warehouse/1/json'>JSON</a> | " +
                "<a href='http://localhost:8080/warehouse/1/xml'>XML</a><br/>" +
                "Wien Hauptbahnhof: <a href='http://localhost:8080/warehouse/2/json'>JSON</a> | " +
                "<a href='http://localhost:8080/warehouse/2/xml'>XML</a><br/>" +
                "Niederösterreich Lager: <a href='http://localhost:8080/warehouse/3/json'>JSON</a> | " +
                "<a href='http://localhost:8080/warehouse/3/xml'>XML</a><br/>" +
                "Burgenland Lager: <a href='http://localhost:8080/warehouse/4/json'>JSON</a> | " +
                "<a href='http://localhost:8080/warehouse/4/xml'>XML</a><br/>";
        return mainPage;
    }

    @RequestMapping(value="/warehouse/{inID}/json", produces = MediaType.APPLICATION_JSON_VALUE)
    public WarehouseData warehouseData( @PathVariable String inID ) {
        return service.getWarehouseData( inID );
    }

    @RequestMapping(value="/warehouse/{inID}/xml", produces = MediaType.APPLICATION_XML_VALUE)
    public WarehouseData warehouseDataXml(@PathVariable String inID) {
        return service.getWarehouseData(inID);
    }
    @GetMapping("/all")
    public List<WarehouseData> getAllWarehouses() {
        // This should return warehouses 1-4 combined
        return service.getAllWarehouseData();
    }
}