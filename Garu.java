package gr;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;
import java.util.Random;

public class Garu extends AdvancedRobot {

    double direcaoMovimento = 1;
    Random random = new Random();
    boolean inimigoDetectado = false;

    public void run() {
        setBodyColor(Color.RED);
        setGunColor(Color.BLACK);
        setRadarColor(Color.RED);
        setScanColor(Color.RED);
        setBulletColor(Color.ORANGE);

        setAdjustRadarForGunTurn(true);
        setAdjustGunForRobotTurn(true);

        while (true) {
            if (!inimigoDetectado) {
                setTurnRadarRight(360);
            }

            setTurnRight(90);
            setAhead(150 * direcaoMovimento);
            execute();
        }
    }

    public void onScannedRobot(ScannedRobotEvent e) {
        inimigoDetectado = true;

        double radarTurn = getHeading() + e.getBearing() - getRadarHeading();
        setTurnRadarRight(Utils.normalRelativeAngleDegrees(radarTurn));

        double anguloDoInimigo = getHeading() + e.getBearing();
        double virarCanhao = Utils.normalRelativeAngleDegrees(anguloDoInimigo - getGunHeading());
        setTurnGunRight(virarCanhao);
		
        if (getGunHeat() == 0) {
            if (e.getDistance() > 200) {
                setFire(1.5);
            } else if (e.getDistance() > 100) {
                setFire(2);
            } else {
                setFire(3);
            }
        }
        direcaoMovimento *= -1;
        setTurnRight(e.getBearing() + 90); 
        setAhead((e.getDistance() > 150 ? 100 : 50) * direcaoMovimento);
    }

    public void onHitByBullet(HitByBulletEvent e) {
        double angulo = Utils.normalRelativeAngleDegrees(90 - (getHeading() - e.getHeading()));
        setTurnRight(angulo);
        setAhead(100);
        direcaoMovimento *= -1;
        scan();
    }

    public void onHitWall(HitWallEvent e) {
        setBack(100);
        setTurnRight(90);
        execute();
        direcaoMovimento *= -1;
    }

    public void onHitRobot(HitRobotEvent e) {
        setBack(100);
        setTurnRight(90);
        setAhead(150);
    }
}
