export const STATIONS = [
  { id: "SBC", name: "KSR Bengaluru", kannada: "ಕೆ.ಎಸ್.ಆರ್ ಬೆಂಗಳೂರು" },
  { id: "MYS", name: "Mysuru Junction", kannada: "ಮೈಸೂರು ಜಂಕ್ಷನ್" },
  { id: "MAJN", name: "Mangaluru Junction", kannada: "ಮಂಗಳೂರು ಜಂಕ್ಷನ್" },
  { id: "UBL", name: "Hubballi Junction", kannada: "ಹುಬ್ಬಳ್ಳಿ ಜಂಕ್ಷನ್" },
  { id: "DVG", name: "Davangere", kannada: "ದಾವಣಗೆರೆ" },
  { id: "HAS", name: "Hassan Junction", kannada: "ಹಾಸನ ಜಂಕ್ಷನ್" },
  { id: "SHV", name: "Shivamogga Town", kannada: "ಶಿವಮೊಗ್ಗ ಟೌನ್" },
  { id: "BAY", name: "Ballari Junction", kannada: "ಬಳ್ಳಾರಿ ಜಂಕ್ಷನ್" },
  { id: "CTA", name: "Chitradurga", kannada: "ಚಿತ್ರದುರ್ಗ" },
  { id: "GOK", name: "Gokak Road", kannada: "ಗೋಕಾಕ್ ರೋಡ್" },
  { id: "BJP", name: "Vijayapura", kannada: "ವಿಜಯಪುರ" },
  { id: "RC", name: "Raichur", kannada: "ರಾಯಚೂರು" },
  { id: "SMET", name: "Shimoga Town", kannada: "ಶಿವಮೊಗ್ಗ ನಗರ" },
  { id: "RRB", name: "Birur Junction", kannada: "ಬೀರೂರು ಜಂಕ್ಷನ್" },
  { id: "ASK", name: "Arsikere Junction", kannada: "ಅರಸೀಕೆರೆ ಜಂಕ್ಷನ್" },
  { id: "TK", name: "Tumakuru", kannada: "ತುಮಕೂರು" },
  { id: "HVR", name: "Haveri", kannada: "ಹಾವೇರಿ" },
  { id: "BWT", name: "Bangarapet Junction", kannada: "ಬಂಗಾರಪೇಟೆ" }
];

export const TRAINS = [
  {
    number: "16515",
    name: "Karwar Express",
    kannadaName: "ಕಾರವಾರ ಎಕ್ಸ್ ಪ್ರೆಸ್",
    time: "11:20 AM",
    platform: "2",
    type: "express",
    status: "On Time",
    coaches: ["ENG", "G1", "G2", "S1", "S2", "S3", "A1", "B1", "G3", "GD"]
  },
  {
    number: "12134",
    name: "Mangaluru Exp",
    kannadaName: "ಮಂಗಳೂರು ಎಕ್ಸ್ ಪ್ರೆಸ್",
    time: "02:45 PM",
    platform: "1",
    type: "superfast",
    status: "Delayed 10m",
    coaches: ["ENG", "G1", "S1", "S2", "B1", "B2", "A1", "G2", "GD"]
  },
  {
    number: "06512",
    name: "Hassan Special",
    kannadaName: "ಹಾಸನ ಸ್ಪೆಷಲ್",
    time: "09:30 AM",
    platform: "3",
    type: "passenger",
    status: "On Time",
    coaches: ["ENG", "G1", "G2", "G3", "G4", "GD"]
  },
  {
    number: "16585",
    name: "SMVB MRDW EXP",
    kannadaName: "ಸ್ಮವ್ಬ್ ಮೃದ್ವ್ ಎಕ್ಸ್ ಪ್ರೆಸ್",
    time: "08:15 PM",
    platform: "4",
    type: "express",
    status: "On Time",
    coaches: ["ENG", "G1", "S1", "S2", "S3", "B1", "B2", "A1", "G2", "GD"]
  }
];

export const COACH_TYPES: Record<string, { name: string; color: string }> = {
  "ENG": { name: "Loco", color: "#1E3A8A" },
  "G": { name: "General", color: "#475569" },
  "S": { name: "Sleeper", color: "#059669" },
  "B": { name: "3AC", color: "#7C3AED" },
  "A": { name: "2AC", color: "#DB2777" },
  "H": { name: "1AC", color: "#EA580C" },
  "GD": { name: "Guard", color: "#475569" }
};
