public class Builder {
    String firstName;

    String lastName;

    String address;

    int age;


    public Builder() {
    }

    public Builder setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public Builder setAge(int age) {
        this.age = age;
        return this;
    }

    public Builder setAddress(String address) {
        this.address = address;
        return this;
    }
    public Builder setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }
    public Person build(){
        return new Person(age,address,lastName,firstName);
    }

















}
