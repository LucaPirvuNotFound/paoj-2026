package com.pao.laboratory03.enums;

public class Priority {
    public enum prio {
        LOW (1, "green") {
            @Override public String getEmoji() { return "🟢";}
        },
        MEDIUM (2, "yellow") {
            @Override public String getEmoji() { return "🟡";}
        },
        HIGH (3, "orange") {
            @Override public String getEmoji() {return "🟠";}
        },
        CRITICAL (4, "red") {
            @Override public String getEmoji() {return "🔴";}
        };

        private int level;
        private String color;

        public abstract String getEmoji();

        prio(int level, String color) {
            this.level = level;
            this.color = color;
        }

        public int getLevel() {
            return level;
        }

        public String getColor() {
            return color;
        }

    }
}
