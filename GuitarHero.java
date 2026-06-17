public class GuitarHero {


    //  main client for implementing full 37-note guitar hero
    //  simulator, played via keyboard
    public static void main(String[] args) {

        String keyboardString = "q2we4r5ty7u8i9op-[=zxdcfvgbnjmk,.;/' ";
        GuitarString[] gs = new GuitarString[37];

        for (int i = 0; i < 37; i++) {
            double freq = 440.0 * Math.pow(2, (i - 24) / 12.0);
            gs[i] = new GuitarString(freq);
        }

        Keyboard kb = new Keyboard();
        while (true) {
            if (kb.hasNextKeyPlayed()) {
                char key = kb.nextKeyPlayed();
                int index = keyboardString.indexOf(key);
                gs[index].pluck();
            }

            double sample = 0.0;
            for (int i = 0; i < 37; i++) {
                sample += gs[i].sample();
            }
            
            StdAudio.play(sample);

            for (int i = 0; i < 37; i++) {
                gs[i].tic();
            }

        }

    }
}
