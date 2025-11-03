package enums;

public enum Enviroment {
    CONNECTION("[jdbc url sda]"),
    DATABASE_NAME("[database]"),
    USER("[user]"),
    PASSWORD("[password]"),
    REPOSITORY_PACKAGE("[package where you have repositories]"),
    ENTITY_PACKAGE("[package where you have entities]"),
    ENTITY_ROUTE("[absolute or relative path to]src\\source\\entities"),
    REPOSITORY_ROUTE("[absolute or relative path to]src\\source\\repositories"),
    ENTITY_TEMPLATE("[absolute or relative path to]src\\filecreator\\entitybase.txt"),
    REPOSITORY_TEMPLATE("[absolute or relative path to]src\\filecreator\\repositorybase.txt");


    private final String manager;

    Enviroment(String manager){
        this.manager = manager;
    }

    @Override
    public String toString(){
        return this.manager;
    }
}
