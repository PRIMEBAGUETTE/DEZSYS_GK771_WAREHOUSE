# Middleware Engineering "REST and Data Formats"

## Aufgabenstellung

## Implementierung
### Warehouse Data anpassen und Item Data Klasse erstellen

Hinzufügen in build.gradle dependencies:

implementation 'com.fasterxml.jackson.dataformat:jackson-dataformat-xml'

Die Klassen brauchen Annotations um die Klassen mit Jackson als XML darzustellen:
```java
@JacksonXmlRootElement(localName = "warehouse")
public class WarehouseData {
    
    
    //getter haben alle 
    @JacksonXmlProperty
    
}
```

### REST Endpoint für Item Data erstellen
Wie beim vorgegebenen JSON beispiel geht es ähnlich mit xml vorausgesetzt die Models haben die Annotations. /all gibt einfach alle 4 Lagerhallen zurück
```java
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
        return service.getAllWarehouseData();
    }
```
### Service Methode get all
```java
public List<WarehouseData> getAllWarehouseData() {
    List<WarehouseData> warehouseList = new ArrayList<>();
    warehouseList.add(simulation.getData("1"));
    warehouseList.add(simulation.getData("2"));
    warehouseList.add(simulation.getData("3"));
    warehouseList.add(simulation.getData("4"));
    return warehouseList;
}
```
### Simulation anpassen
Testdaten werden für 4 Standorte generiert
### HTML consumer
## Quellen
