package entities;

public class OutsourcedEmployee extends Employee{
    private Double addtionalChange;

    public OutsourcedEmployee(){
    }

    public OutsourcedEmployee(String name, Integer hours, Double valuePerHour, Double addtionalChange) {
        super(name, hours, valuePerHour);
        this.addtionalChange = addtionalChange;
    }

    @Override
    public Double payment(){
        return super.payment() + addtionalChange * 1.10;
    }

    public Double getAddtionalChange() {
        return addtionalChange;
    }

    public void setAddtionalChange(Double addtionalChange) {
        this.addtionalChange = addtionalChange;
    }

}
