package frc.robot;

public class Constants {
    public class ArmConstants{
        public class HardwareConstants{
            public static int armMotorID = 21;
            public static int encoderID = 3;
            
        }
        public class ControlConstants{
            public static boolean armMotorInverted = true;
            public static boolean encoderInverted = true;
            public static double encoderExpectedZero = -0.441;

            public static double kP = 0.0;
            public static double kI = 0.0;
            public static double kD = 0.0;

            public static double kG = 0.0;
            public static double kV = 0.0;
            public static double kA = 0.0;
            public static double kS = 0.0;
        
            public static double COMOffset = 0.013194;

            public static final double A1Position = 0.31;
        }
    }
}
