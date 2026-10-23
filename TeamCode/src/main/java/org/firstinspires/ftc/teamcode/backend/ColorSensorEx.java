package org.firstinspires.ftc.teamcode.backend;

import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;

import java.nio.ByteBuffer;

public class ColorSensorEx {
    private final ColorSensor colorSensor;

    public ColorSensorEx(HardwareMap hardwareMap, String sensorName){
        colorSensor = hardwareMap.get(ColorSensor.class, sensorName);
    }

    public byte[] getARGB(){
        return ByteBuffer.allocate(4).putInt(colorSensor.argb()).array();
    }
}
