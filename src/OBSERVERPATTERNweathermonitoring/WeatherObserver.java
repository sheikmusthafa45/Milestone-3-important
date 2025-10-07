package OBSERVERPATTERNweathermonitoring;

import java.util.*;

//Observer interface
interface WeatherObserver {
void update(double temperature, double humidity, double pressure);
}