import React from 'react';
import { View, Image, StyleSheet } from 'react-native';


export default function Disc() {
    return (
        <View style={styles.rowContainer}>
            <View style={styles.faderContainer}>
                <View style={styles.faderTrack}></View>
                <View style={styles.faderKnob}></View>
            </View>

            <VinylRecord size={240} />
        </View>
    );
}

export function fader(){
    return (
        <View style={styles.faderContainer}>
            <View style={styles.faderTrack}></View>
            <View style={styles.faderKnob}></View>
        </View>
    );

}



export function VinylRecord({ size = 240 }) {
  const labelSize = size * 0.36; // Standard vinyl label ratio
  const holeSize = size * 0.03;  // Center spindle hole

  return (
    <View style={styles.container}>
      {/* 1. Outer Black Vinyl Disc */}
      <View
        style={[
          styles.disc,
          {
            width: size,
            height: size,
            borderRadius: size / 2,
          },
        ]}
      >
        {/* Optional subtle groove ring */}
        <View
          style={[
            styles.groove,
            {
              width: size * 0.72,
              height: size * 0.72,
              borderRadius: (size * 0.72) / 2,
            },
          ]}
        >
          {/* 2. Center Album Label */}
          <View
            style={[
              styles.label,
              {
                width: labelSize,
                height: labelSize,
                borderRadius: labelSize / 2,
              },
            ]}
          >
            {/* 3. Center Spindle Hole */}
            <View
              style={[
                styles.spindleHole,
                {
                  width: holeSize,
                  height: holeSize,
                  borderRadius: holeSize / 1,
                },
              ]}
            />
          </View>
        </View>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    alignItems: 'center',
    justifyContent: 'center',
  },
  rowContainer: {
    flexDirection: 'row',
    alignItems: 'center',
    justifyContent: 'center',
  },
  disc: {
    backgroundColor: '#121212', // Deep vinyl black
    alignItems: 'center',
    justifyContent: 'center',
    // Subtle outer rim highlight
    borderWidth: 2,
    borderColor: '#2a2a2a',
    // Shadow for depth
    shadowColor: '#000',
    shadowOffset: { width: 0, height: 6 },
    shadowOpacity: 0.35,
    shadowRadius: 8,
    elevation: 8,
  },
  groove: {
    alignItems: 'center',
    justifyContent: 'center',
    borderWidth: 1,
    borderColor: 'rgba(255, 255, 255, 0.07)', // Faint light reflection
  },
  label: {
    backgroundColor: '#e11d48', // Fallback color if no album art is passed
    alignItems: 'center',
    justifyContent: 'center',
    overflow: 'hidden', // Clips the <Image> into a circle
    borderWidth: 2,
    borderColor: '#000000',
  },
  spindleHole: {
    backgroundColor: '#ffffff', // Match your screen's background color
    borderWidth: 1,
    borderColor: '#333333',
  },
    faderContainer: {
    width: 40,
    height: 200,
    justifyContent: 'center',
    alignItems: 'center',
    margin: 10,
    },
    faderTrack: {
    width: 10,
    height: '100%',
    backgroundColor: '#ccc',
    borderRadius: 5,
    },
    faderKnob: {
    width: 30,
    height: 30,
    backgroundColor: '#333',
    borderRadius: 15,
    position: 'absolute',
    top: '50%',
    marginTop: -15, // Half of knob height to center it
    },
        
});

