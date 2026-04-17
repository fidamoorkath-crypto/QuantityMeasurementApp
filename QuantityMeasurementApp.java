public class QuantityMeasurementApp {

    enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084); // 1 cm ≈ 0.0328084 feet

        private final double conversionFactorToFeet;

        LengthUnit(double conversionFactorToFeet) {
            this.conversionFactorToFeet = conversionFactorToFeet;
        }

        public double getConversionFactorToFeet() {
            return conversionFactorToFeet;
        }
    }

    static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            QuantityLength that = (QuantityLength) obj;
            double thisInFeet = this.value * this.unit.getConversionFactorToFeet();
            double thatInFeet = that.value * that.unit.getConversionFactorToFeet();
            return Math.abs(thisInFeet - thatInFeet) < 1e-6;
        }
    }

    public static void main(String[] args) {
        // UC1: Feet equality
        QuantityLength f1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength f2 = new QuantityLength(1.0, LengthUnit.FEET);
        System.out.println("Feet 1.0 == Feet 1.0: " + f1.equals(f2)); // true

        // UC2: Inches
        QuantityLength i1 = new QuantityLength(1.0, LengthUnit.INCHES);
        QuantityLength i2 = new QuantityLength(1.0, LengthUnit.INCHES);
        System.out.println("Inch 1.0 == Inch 1.0: " + i1.equals(i2)); // true

        // UC3: Cross unit
        QuantityLength ft = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inch12 = new QuantityLength(12.0, LengthUnit.INCHES);
        System.out.println("Feet 1.0 == Inch 12.0: " + ft.equals(inch12)); // true

        // UC4: Yards
        QuantityLength yd = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength ft3 = new QuantityLength(3.0, LengthUnit.FEET);
        System.out.println("Yard 1.0 == Feet 3.0: " + yd.equals(ft3)); // true

        QuantityLength inch36 = new QuantityLength(36.0, LengthUnit.INCHES);
        System.out.println("Yard 1.0 == Inch 36.0: " + yd.equals(inch36)); // true

        // Centimeters
        QuantityLength cm1 = new QuantityLength(1.0, LengthUnit.CENTIMETERS);
        QuantityLength inch0_3937 = new QuantityLength(0.393701, LengthUnit.INCHES);
        System.out.println("Cm 1.0 == Inch 0.393701: " + cm1.equals(inch0_3937)); // true
    }
}