package relojdigital12v2;

/**
 * Proyecto version 2 de RelojDisplay
 * Lizbeth Rodriguez Avelar
 */
public class ClockDisplay12V2 {

    private NumberDisplay hours;   // 0..23
    private NumberDisplay minutes; // 0..59
    private String displayString;

    public ClockDisplay12V2() {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        updateDisplay();
    }

    public ClockDisplay12V2(int hour, int minute) {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        setTime(hour, minute);
    }

    public void timeTick() {
        minutes.increment();
        if (minutes.getValue() == 0) {
            hours.increment();
        }
        updateDisplay();
    }

    // hour en formato 24h: 0..23
    public void setTime(int hour, int minute) {
        hours.setValue(hour);
        minutes.setValue(minute);
        updateDisplay();
    }

    public String getTime() {
        return displayString;
    }

    private void updateDisplay() {
        int rawHour = hours.getValue();   // 0..23
        boolean isPM = rawHour >= 12;

        int displayHour = rawHour % 12;   // 0..11
        if (displayHour == 0) {
            displayHour = 12;
        }

        String hourStr = (displayHour < 10 ? "0" : "") + displayHour;
        String sufijo = isPM ? "pm" : "am";

        displayString = hourStr + ":" + minutes.getDisplayValue() + sufijo;
    }
}

