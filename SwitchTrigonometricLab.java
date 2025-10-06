import java.util.Scanner;
import static java.lang.Math.*;

public class SwitchTrigonometricLab {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("1.");
        System.out.print(" Enter angle in degrees: ");
        double angleDeg = input.nextDouble();
        double angleRad = Math.toRadians(angleDeg);

        System.out.println("Choose a function: 1=Sine, 2=Cosine, 3=Tangent, 4=All three ");
        int choice = input.nextInt();
        double result = 0;

        switch (choice) {
            case 1:
                if (angleDeg == 0) {
                    System.out.println("sin(0) = 0");
                } else if (angleDeg == 90) {
                    System.out.println("sin(90) = 1");
                } else {
                    System.out.println("sin(" + angleDeg + ") = " + Math.sin(angleDeg));
                }
                break;

            case  2:
                if (choice == 0) {
                    System.out.println("cos(" + angleDeg + ") = 1");
                } else if (angleDeg == 90) {
                    System.out.println("cos(" + angleDeg + ") = 0");
                } else {
                    System.out.println("cos(" + angleDeg + ") = " + Math.cos(angleDeg));
                }
                break;

            case 3:
                if (Math.abs(angleDeg - 90) <= 1 || Math.abs(angleDeg - 270) <= 1) {
                    System.out.println("Warning: tan(" + angleDeg + ") is undefined or very large (near 90° or 270°).");
                } else if (angleDeg == 45) {
                    System.out.println("tan(" + angleDeg + ") = 1");
                } else {
                    System.out.println("tan(" + angleDeg + ") = " + Math.tan(angleRad));
                }
                break;

            case 4:
                if (angleDeg == 0) {
                    System.out.println("sin(0) = 0");
                } else if (angleDeg == 90) {
                    System.out.println("sin(90) = 1");
                } else {
                    System.out.println("sin(" + angleDeg + ") = " + Math.sin(angleDeg));
                }

                if (choice == 0) {
                    System.out.println("cos(" + angleDeg + ") = 1");
                } else if (angleDeg == 90) {
                    System.out.println("cos(" + angleDeg + ") = 0");
                } else {
                    System.out.println("cos(" + angleDeg + ") = " + Math.cos(angleDeg));
                }

                if (Math.abs(angleDeg - 90) <= 1 || Math.abs(angleDeg - 270) <= 1) {
                    System.out.println("Warning: tan(" + angleDeg + ") is undefined or very large (near 90° or 270°).");
                } else if (angleDeg == 45) {
                    System.out.println("tan(" + angleDeg + ") = 1");
                } else {
                    System.out.println("tan(" + angleDeg + ") = " + Math.tan(angleRad));
                }
                break;
                /* Critical Thinking (Problem 1):
                   1. I learned that Java's trig functions only work in radians,
                      so I have to convert degrees to radians before using them.

                   2. Some angles make the functions blow up (like tan(90)),
                      and that’s because the denominator becomes zero.

                   3. I can change my program by adding new cases for cosecant, secant, and cotangent.
                      Which is just the opposite of sine, cosine, and tangent. So csc = 1/sin, sec = 1/cos, and cot = 1/tan.

                 */

        }
        System.out.println();
        System.out.print("2.");
        System.out.print(" Enter angle in degrees (0-360): ");
        int angle = input.nextInt();

        angle = angle % 360;

        switch (angle) {
            case 90:
                    System.out.println("angle: " + angle + " = On positive Y-axis.");
                break;
            case 360:
                System.out.println("angle: " + angle + " = On positive X-axis.");
                break;
            case 180:
                System.out.println("angle:" + angle + " = On negative X-axis");
                break;
            case 270:
                System.out.println("angle:" + angle + " = On negative Y-axis");
                break;
            default:
                if (angle > 0 && angle < 90) {
                    System.out.println("angle:" + angle + " = Quadrant I");
                } else if (angle > 90 && angle < 180) {
                    System.out.println("angle:" + angle + " = Quadrant II");
                } else if (angle > 180 && angle < 270) {
                    System.out.println("angle:" + angle + " = Quadrant III");
                } else {
                    System.out.println("angle:" + angle + " = Quadrant IV");
                }
                break;
                /* Critical Thinking (Problem 2):
                   1. We need to "normalize" angles so that they will always
                      stay between 0 and 360 degrees, otherwise it’s confusing.

                   2. The signs of sine, cosine, and tangent changes depending
                      on which quadrant the angle is in.

                   3. Special cases like 90 or 180 are tricky because the angle
                      lands exactly on the axis and doesn’t fit on any of all four quadrants.

                 */

        }
        System.out.println();
        System.out.print("3. ");
        System.out.println("What side you know? .");
        System.out.println("1 - Two sides.");
        System.out.println("2 - One side + one angle.");

        double a = 0;
        double b = 0;
        double c = 0;

        double A = 0;
        double B = 0;
        double C = 90;

        choice = input.nextInt();

        boolean valid = true;

        switch (choice) {
            case 1:
                System.out.print("Enter side a: ");
                a = input.nextDouble();

                System.out.println("Enter side b:");
                b = input.nextDouble();

                if (a <= 0 || b <= 0) {
                    System.out.println("Error: All sides must be positive.");
                    return;
                }


                System.out.println("c = " + Math.sqrt(a*a + b*b));
                break;

            case 2:
                System.out.println("Enter known side: ");
                a = input.nextDouble();
                System.out.println("Enter known angle: ");
                A = input.nextDouble();

                if (a > 0 && A > 0 && A < 90) {
                    c = a / Math.sin(Math.toRadians(A));
                    b = Math.sqrt(c * c - a * a);
                    B = 90 - A;
                } else {
                    valid = false;
                }
                break;

            default:
                valid = false;

        }
        if (valid) {
            double area = 0.5 * a * b;
            System.out.println("Results: ");
            System.out.printf("Side a: %.3f\n", a);
            System.out.printf("Side b: %.3f\n", b);
            System.out.printf("Hypotenuse c: %.3f\n", c);

            System.out.printf("Angle A: %.3f°\n", A);
            System.out.printf("Angle B: %.3f°\n", B);
            System.out.printf("Angle C: %.3f°\n", C);
            System.out.printf("Area: %.3f\n", area);

        } else {
            System.out.println("Invalid input");
        }
        /* Critical Thinking (Problem 3):
           1. I used the Pythagorean theorem (a² + b² = c²) to fill in
              the missing side. It’s simple but very powerful.

           2. In case 1 I program it to calculates the hypotenuse.
              In case 2 I program it to calculates the hypotenuse,and the other leg, and the missing angle.

           3. In case 1 its safe because any two positive sides always form a valid right triangle.
              In case 2 If the angle is out of range (0° or 90°) it will read it as invalid.

         */



        System.out.println();
        System.out.print("4. ");
        System.out.println("Enter angle in degrees: ");

        double Deg = input.nextDouble();
        double theta = Math.toRadians(Deg);

        System.out.println("Choose Identity for you to verify: ");
        System.out.println("1. sin²θ + cos²θ = 1");
        System.out.println("2. 1 + tan²θ = sec²θ");
        System.out.println("3. sin(2θ) = 2sinθcosθ");
        System.out.print("Enter choice (1-3): ");

        int choices = input.nextInt();

        final double TOLERANCE = 1e-6;

        switch (choices) {
            case 1: {
                double leftSide = Math.pow(Math.sin(theta), 2) + Math.pow(Math.cos(theta), 2);
                double rightSide = 1.0;

                if (Math.abs(leftSide - rightSide) < TOLERANCE) {
                    System.out.println("TRUE!");
                } else {
                    System.out.println("Identity does NOT hold. Difference = " + (leftSide - rightSide));
                }
                break;
            }
            case 2: {
                if (Math.abs(Math.cos(theta)) < TOLERANCE) {
                    System.out.println("Undefined: cosθ = 0, sec and tan cannot be calculated.");
                } else {
                    double leftSide = 1 + Math.pow(Math.tan(theta), 2);
                    double rightSide = 1 / Math.pow(Math.cos(theta), 2);

                    if (Math.abs(leftSide - rightSide) < TOLERANCE) {
                        System.out.println("Identity holds true!");
                    } else {
                        System.out.println("Identity does NOT hold. Difference = " + (leftSide - rightSide));
                    }
                }
                break;

            }
            /* Critical Thinking (Problem 4):
               1. We use tolerance because numbers in the computer are not always exact,
                  so checking if they are exactly the same can give wrong results.

               2. The identity 1+tan^2θ = sec^2θ has the most problems because
                  when cosθ is very small, the numbers can become very big and make mistakes

               3. We can make the program bigger by adding more formulas, letting the user
                  type their own, or checking the formulas with many angles instead of just one.
             */

        }
        System.out.println();
        System.out.print("5. ");
        System.out.println("Enter amplitude: ");
        double amplitude = input.nextDouble();

        System.out.print("Enter frequency (Hz): ");
        double frequency = input.nextDouble();

        System.out.print("Enter phase shift (radians): ");
        double phaseShift = input.nextDouble();

        System.out.print("Enter time value (seconds): ");
        double time = input.nextDouble();

        double omega = 2 * Math.PI * frequency;
        double value = amplitude * Math.sin(omega * time + phaseShift);

        System.out.println("Instantaneous value: " + value);

        String state;
        if (Math.abs(value - amplitude) < TOLERANCE) {
            state = "Peak";
        } else if (Math.abs(value + amplitude) < TOLERANCE) {
            state = "Trough";
        } else if (Math.abs(value) < TOLERANCE) {
            state = "Zero Crossing";
        } else {
           state = "Other";
        }
        System.out.println("Wave state: " + state);

        double k = Math.ceil(((omega * time + phaseShift) - Math.PI/2) / (2 * Math.PI));
        double nextPeak = (Math.PI/2 + 2 * Math.PI * k - phaseShift) / omega;
        System.out.println("Next peak at: " + nextPeak + " seconds");

        switch (state) {
            case "Peak":
                System.out.println("The wave is at its highest point.");
                break;
            case "Trough":
                System.out.println("The wave is at its lowest point.");
                break;
            case "Zero Crossing":
                System.out.println("The wave is crossing the axis.");
                break;
            default:
                System.out.println("The wave is between peak and trough.");
        }
        /* Critical Thinking (Problem 5):
           1. The program checks the value of the wave. If the value is the same as the amplitude (positive), it means the wave is at the top or peak.
              If the value is the same as the negative amplitude, it means the wave is at the bottom or trough.
              If the value is zero, the wave is crossing the middle line.

           2. The program uses this formula (ωt + ϕ, is equal to π/2 + 2kπ) to solve for the next time.
              It then uses Math.ceil to make sure it finds the next peak in the future, not one that already happened.

           3. To handle other waves, we change the formula. For example, for a cosine wave we use cosine instead of sine.
              For a square wave, we check if sine is positive or negative and set the value to top or bottom.
              For triangle or sawtooth waves, we can use simple step-by-step formulas.
              A menu with a switch can let the user choose the wave type.
         */









    }
}
