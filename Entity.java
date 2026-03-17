abstract class Entity {
    private String id ;
    private String createdAt;
    public Entity(String id , String createdAt){
        this.id=id;
        this.createdAt=createdAt;
    }
    public String getId(){
        return id;
    }
    public String getcreatedAt(){
        return createdAt;
    }
    abstract void printInfo();
}
