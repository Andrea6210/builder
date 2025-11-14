public class Main{
    public static void main(String[] args){
        Builder builder = new Builder();
        builder.setFirstName("Mario");
        builder.setLastName("Rossi");
        Person persona1 =builder.build();

        Builder builder2 = new Builder();
        builder2.setFirstName("Maria");
        builder2.setLastName("Rossina");
        Person persona2 =builder2.build();

        System.out.println(""+ persona1);
        System.out.println(""+ persona2);

    }
}