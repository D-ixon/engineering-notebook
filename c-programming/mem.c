#include <stdio.h>
#include <stdint.h>

typedef struct {
    uint16_t temperature;
    uint16_t pressure;
    uint16_t altitude;
} SensorData;

int main(void) {
    SensorData sensor = {
        .temperature = 28,
        .pressure = 1013,
        .altitude = 120
    };

    SensorData *ptr = &sensor;

    printf("Temperature: %u\n", ptr->temperature);

    return 0;
}