package h1;

public class Zahl {
        public boolean even;
        public boolean small;
        public boolean positive;
        public int num;

        public void setEven() {
            int abs = Math.abs(num);
            this.even = (abs % 2 == 0);
        }

        public void setSmall() {
            this.small = (num < 100);
        }

        public void setPositive() {
            this.positive = (num > 0);
        }
}
