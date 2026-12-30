#ifndef BMP580_DEFS_H
#define BMP580_DEFS_H

#include <stdint.h>

// REGISTER ADDRESSES
#define CMD 0x7E

#define OSR_EFF 0x38
#define ODR_CONFIG 0x37
#define OSR_CONFIG 0x36
#define OOR_CONFIG 0x35
#define OOR_RANGE 0x34
#define OOR_THE_P_MSB 0x33
#define OOR_THE_P_LSB 0x32
#define DSP_IIR 0x31
#define DSP_CONFIG 0x30

#define NVM_DATA_MSB 0x2D
#define NVM_DATA_LSB 0x2C
#define NVM_ADDR 0x2B

#define FIFO_DATA 0x7F
#define STATUS 0x02
#define INT_STATUS 0x00

// Reserved register addresses
#define 
#define
#define
#define
#define
#define
#define
#define
#define
#define
#define
#define


#define FIFO_SEL 0x18
#define FIFO_COUNT 0x17
#define FIFO_CONFIG 0x16
#define INT_SOURCE 0x15
#define INT_CONFIG 0x14
#define DRIVE_CONFIG 0x13

#define CHIP_STATUS 0x11

#define REV_ID 0x02
#define CHIP_ID 0x01
