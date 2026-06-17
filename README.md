# Guitar String Simulation

## Overview
This project implements a real-time **digital audio synthesis engine** for plucked string instruments using the **Karplus–Strong algorithm**.

The system simulates vibrating guitar strings by modeling wave propagation in a discretized string and generating audio samples in real time, enabling an interactive keyboard-controlled instrument.

## Approach
Each string is represented as a fixed-length ring buffer of audio samples, where buffer length determines the string’s fundamental frequency.

String excitation is simulated by initializing the buffer with **white noise**, representing the energy introduced by a pluck.

Successive samples are generated using the **Karplus–Strong recurrence**, which applies averaging and energy decay to emulate damped string vibration.

## Implementation Details
The project includes:

- A custom **ring buffer** supporting constant-time enqueue/dequeue via cyclic indexing  
- A `GuitarString` model built on top of the ring buffer  
- Real-time synthesis of **37 chromatic notes** spanning 110–880 Hz  
- Audio superposition to support simultaneous notes and chord playback  

The simulation produces realistic decay and harmonic behavior while maintaining low-latency playback.

## Concepts Used
- Digital signal processing  
- Circular buffers  
- Real-time audio synthesis  
- Wave simulation   

## Purpose
This assignment demonstrates how efficient data structures and recursive signal-processing algorithms can be combined to simulate physically realistic audio in real time.