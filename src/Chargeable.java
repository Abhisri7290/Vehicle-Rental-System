// Interface implemented only by electric vehicles (demonstrates that not every
// Vehicle subtype needs the same extra behaviour -> interface segregation)
public interface Chargeable {
    void charge();
    int getBatteryPercentage();
}
