///// SHOWS GOOD EXAMPLE OF USING AN INHERITANCE HIERARCHY WITH A UNIT TEST


import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class PracticeTest {

    public abstract class AbstractStudent {

        protected String name;
        protected int units;

        public AbstractStudent(String name, int units) {
            this.name = name;
            this.units = units;
        }

        public abstract double getTuitionDue();
    }

    public class InState extends AbstractStudent {

        public InState(String name, int units) {
            super(name, units);
        }

        @Override
        public double getTuitionDue() {
            if (units < 12.0) {
                return 500.00 * units;
            } else {
                return 6000.00;
            }
        }
    }

    public class OutOfState extends AbstractStudent {

        public OutOfState(String name, int units) {
            super(name, units);
        }

        @Override
        public double getTuitionDue() {
            if (units < 12.0) {
                return 1000.00 * units + 150.00;
            } else {
                return 12000.00 + 150.00;
            }
        }
    }

    @Test
    public void testInState() {
        AbstractStudent inState = new InState("Kim", 15);
        assertEquals(6000.00, inState.getTuitionDue(), 0.01);

        AbstractStudent out1 = new OutOfState("Chris", 15);
        assertEquals(12150.00, out1.getTuitionDue(), 0.01);
    }
}
