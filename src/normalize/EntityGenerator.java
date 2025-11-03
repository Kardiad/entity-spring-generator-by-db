package normalize;

import enums.Enviroment;
import enums.PackageClass;
import enums.SqlType;
import filecreator.FileWrapper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EntityGenerator extends Normalize {

    private String primaryKey = "" +
            "\t@Id\n" +
            "\t@GeneratedValue(strategy = GenerationType.IDENTITY)\n" +
            "\tprivate Long {{fieldName}};\n";
    private String columnGeneric = "" +
            "\t@Column({{columnParams}})\n"
            +"\tprivate {{type}} {{fieldName}};\n";
    private String manyToOne = "" +
            "\t@ManyToOne\n" +
            "\t@JoinColumn({{columnsParams}})\n" +
            "\tprivate {{type}} {{fieldName}};";
    private String oneToMany = "" +
            "\t@OneToMany({{columnsParams}})\n" +
            "\tprivate List<{{type}}> {{fieldName}};";
    private String getter = " " +
            "\tpublic {{type}} get{{fieldNameNoCamelCase}}(){\n" +
            "\t   return this.{{fieldName}};\n" +
            "\t}";
    private String setter = " " +
            "\tpublic void set{{fieldNameNoCamelCase}}({{type}} {{fieldName}}){\n" +
            "\t   this.{{fieldName}} = {{fieldName}};\n" +
            "\t}";
    private String entity;
    private String entityClass;
    private String tableName;
    private Map<String, String> classAndPackages;
    private List<Map<String, Object>> databaseMetadata;
    private List<Map<String, String>> entitiesGenerated;

    public EntityGenerator(String entity, List<Map<String, Object>> databaseMetadata){
        this.entity = localeString(entity);
        this.tableName = entity;
        FileWrapper file = new FileWrapper(Enviroment.ENTITY_TEMPLATE.toString());
        this.entityClass = file.readFile();
        this.entityClass = this.entityClass.replaceAll("\\{\\{entityPackage}}", Enviroment.ENTITY_PACKAGE.toString());
        this.databaseMetadata = databaseMetadata;
    }

    public void addColumnsToEntity(){
        //Step 1 and 2: Make every field, getters and setters
        this.classAndPackages = this.makeClassAndPackages();
        //Step 3: write class in a java file
        this.createFiles();
    }

    private void createFiles(){
        FileWrapper reader = new FileWrapper(Enviroment.ENTITY_TEMPLATE.toString());
        FileWrapper writer = new FileWrapper(Enviroment.ENTITY_ROUTE.toString()+"/"+this.entity+".java");
        writer.generateFile(reader
                .readFile()
                .replace("{{entityPackage}}", Enviroment.ENTITY_PACKAGE.toString())
                .replace("{{entity}}", this.entity)
                .replace("{{data}}", classAndPackages.get("classToWrite"))
                .replace("{{packages}}", classAndPackages.get("packages"))
                .replace("{{tableName}}", this.tableName)
        );
    }

    private Map<String, String> makeClassAndPackages(){
        String classToWrite = "";
        String packages = "";
        Map<String, String> returnnable = new HashMap<String, String>();
        for(Map<String, Object> column : this.databaseMetadata){
            String template = this.selectedTemplate(column);
            String fullEntity = this.getType(column, this
                    .getColumnParams(column,
                            this.getColumnName(
                                    column,
                                    template)
                    )
            )+"\n";
            //Step 2 make every getters and setters;
            String getters = this.getType(column,
                    this.getMethodName(column,
                            this.getColumnName(column, this.getter)
                    ))+"\n";
            String setters = this.getType(column,
                    this.getMethodName(column,
                            this.getColumnName(column, this.setter)
                    ))+"\n";
            //Step 3 take every package
            packages += "import "+PackageClass.getPackageByClass(SqlType.fromSqlType(column.get("COLUMN_TYPE").toString()).toUpperCase())+";\n";
            classToWrite +=fullEntity+getters+setters;
        }
        returnnable.put("class", classToWrite);
        returnnable.put("packages", packages);
        return returnnable;
    }

    private String selectedTemplate(Map<String, Object> metadata){
        // We need to validate if the field is the primary key or not
        if(metadata.get("COLUMN_KEY").toString().equals("PRI")){
            return this.primaryKey;
        }
        return this.columnGeneric;
    }

    //I leave this in case to make one to many or many to one fields
    private String getColumnParams(Map<String, Object> columnMetadata, String template){
        return this.getGenericColumnString(template, columnMetadata);
    }

    private String getColumnName(Map<String, Object> metadata, String template){
        return template.replace("{{fieldName}}", cammelCase(metadata.get("COLUMN_NAME").toString()));
    }

    private String getMethodName(Map<String, Object> metadata, String template){
        return template.replace("{{fieldNameNoCamelCase}}", localeString(metadata.get("COLUMN_NAME").toString()));
    }

    private String getType(Map<String, Object> metadata, String template){
        if(metadata.get("COLUMN_KEY").toString().equals("PRI")){
            return template.replace("{{type}}", SqlType.fromSqlType(String.valueOf(SqlType.BIGINT)));
        }
        return template.replace("{{type}}", SqlType.fromSqlType(metadata.get("COLUMN_TYPE").toString()));
    }

    private String getGenericColumnString(String template, Map<String, Object> metadata){
        return template.replace("{{columnParams}}", "name = \"" + metadata.get("COLUMN_NAME").toString() + "\""
                + ((metadata.get("CHARACTER_MAXIMUM_LENGTH") != null ? ",length = \""+metadata.get("CHARACTER_MAXIMUM_LENGTH").toString()+"\"" : ""))
                + ((metadata.get("IS_NULLABLE").toString().equals("YES")  ? ",nullable = \"true\"" : ",nullable = \"false\""))
                + ((metadata.get("COLUMN_KEY")).toString().equals("UNI") ? ",unique = \"true\"" : ""));
    }

}
