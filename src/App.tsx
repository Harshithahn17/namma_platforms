import React, { useState, useEffect, useRef } from 'react';
import { 
  Train, 
  MapPin, 
  Search, 
  ChevronLeft, 
  ChevronRight, 
  Clock, 
  Info, 
  LogOut, 
  Volume2, 
  Layout, 
  User, 
  Phone,
  AlertCircle,
  LayoutGrid,
  Mic,
  MicOff,
  X
} from 'lucide-react';
import { motion, AnimatePresence } from 'motion/react';
import { STATIONS, TRAINS, COACH_TYPES } from './data';

type View = 'login' | 'home' | 'station-view';

export default function App() {
  const [currentView, setCurrentView] = useState<View>('login');
  const [selectedStation, setSelectedStation] = useState<typeof STATIONS[0] | null>(null);
  const [searchTerm, setSearchTerm] = useState('');
  const [mobileNumber, setMobileNumber] = useState('');
  const [isListening, setIsListening] = useState(false);
  const recognitionRef = useRef<any>(null);

  useEffect(() => {
    // @ts-ignore
    const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
    if (SpeechRecognition) {
      recognitionRef.current = new SpeechRecognition();
      const recognition = recognitionRef.current;
      recognition.continuous = false;
      recognition.interimResults = false;
      recognition.lang = 'kn-IN'; // Default to Kannada

      recognition.onresult = (event: any) => {
        const transcript = event.results[0][0].transcript;
        // Clean the transcript: trim spaces and remove trailing full stop
        const cleanedTranscript = transcript.trim().replace(/\.$/g, '');
        setSearchTerm(cleanedTranscript);
        setIsListening(false);
      };

      recognition.onnomatch = () => {
        setIsListening(false);
      };

      recognition.onerror = (event: any) => {
        console.error('Speech error:', event.error);
        setIsListening(false);
      };

      recognition.onend = () => {
        setIsListening(false);
      };
    }
  }, []);

  const toggleListening = () => {
    if (isListening) {
      recognitionRef.current?.stop();
      setIsListening(false);
    } else {
      try {
        recognitionRef.current?.start();
        setIsListening(true);
      } catch (err) {
        console.error(err);
      }
    }
  };

  const navigateTo = (view: View, data?: any) => {
    if (view === 'station-view') setSelectedStation(data);
    setCurrentView(view);
    setSearchTerm('');
  };

  const speak = (text: string) => {
    const utterance = new SpeechSynthesisUtterance(text);
    const voices = window.speechSynthesis.getVoices();
    const knVoice = voices.find(v => v.lang.includes('kn'));
    if (knVoice) utterance.voice = knVoice;
    utterance.lang = 'kn-IN';
    utterance.rate = 0.85;
    window.speechSynthesis.speak(utterance);
  };

  const announceTrain = (train: typeof TRAINS[0]) => {
    const timeParts = train.time.split(' ');
    const [h, m] = timeParts[0].split(':');
    const period = timeParts[1] === 'AM' ? 'ಬೆಳಿಗ್ಗೆ' : 'ಸಂಜೆ';
    
    const announcement = `${train.kannadaName}, ರೈಲು ಸಂಖ್ಯೆ ${train.number.split('').join(' ')}, ${period} ${parseInt(h)} ಗಂಟೆ ${parseInt(m)} ನಿಮಿಷಕ್ಕೆ, ಪ್ಲಾಟ್‌ಫಾರ್ಮ್ ಸಂಖ್ಯೆ ${train.platform} ಕ್ಕೆ ಬರಲಿದೆ.`;
    speak(announcement);
  };

  const login = () => {
    if (mobileNumber.length === 10) {
      navigateTo('home');
    } else {
      alert('10 ಸಂಖ್ಯೆಗಳನ್ನು ನಮೂದಿಸಿ / Enter 10 digits');
    }
  };

  return (
    <div className="pixel-6-frame">
      <div className="status-bar bg-rail-blue">
        <span>17:07</span>
        <div className="flex gap-1.5 items-center">
          <div className="w-3 h-3 bg-white/20 rounded-sm"></div>
          <div className="w-4 h-4 bg-white/20 rounded-full"></div>
          <div className="w-5 h-3 bg-white rounded-sm"></div>
        </div>
      </div>
      <div className="pixel-6-camera"></div>
      <div className="pixel-6-screen scrollbar-hide">
        <AnimatePresence mode="wait">
          {currentView === 'login' && (
            <motion.div 
              key="login"
              initial={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              exit={{ opacity: 0 }}
              className="min-h-full flex flex-col items-center justify-center p-6 space-y-12 bg-rail-blue"
            >
              <div className="text-center space-y-2">
                <h1 className="text-5xl font-black text-rail-yellow tracking-tighter">NAMMA</h1>
                <p className="text-xl font-black text-white tracking-[0.3em] ml-2 -mt-4 opacity-90">PLATFORM</p>
              </div>

              <div className="w-full max-w-sm bg-white rounded-[40px] p-8 shadow-2xl space-y-6">
                <div className="space-y-1">
                  <h2 className="text-lg font-black text-rail-blue">Mobile Login</h2>
                  <p className="text-[10px] font-bold text-gray-400 uppercase tracking-widest">ಲಾಗಿನ್ ಮಾಡಿ</p>
                </div>

                <div className="space-y-4">
                  <div className="relative">
                    <Phone className="absolute left-4 top-1/2 -translate-y-1/2 text-gray-400" size={18} />
                    <input 
                      type="tel" 
                      placeholder="10 Digit Number" 
                      maxLength={10}
                      value={mobileNumber}
                      onChange={(e) => setMobileNumber(e.target.value.replace(/\D/g, ''))}
                      className="w-full bg-gray-50 border-2 border-gray-100 p-4 pl-12 rounded-2xl text-base font-bold outline-none focus:border-rail-blue transition-all"
                    />
                  </div>
                  <button 
                    onClick={login}
                    className="w-full bg-rail-blue text-white p-4 rounded-2xl font-black text-base shadow-lg active:scale-95 transition-all flex items-center justify-center gap-2"
                  >
                    GO / ಹೋಗಿ
                    <ChevronRight size={18} />
                  </button>
                </div>
              </div>
            </motion.div>
          )}

          {currentView === 'home' && (
            <motion.div 
              key="home"
              initial={{ x: 300, opacity: 0 }}
              animate={{ x: 0, opacity: 1 }}
              exit={{ x: -300, opacity: 0 }}
              className="min-h-full flex flex-col bg-rail-blue"
            >
              <header className="p-6 pb-8 flex justify-between items-start text-white">
                <div>
                  <span className="text-[8px] opacity-70 font-black uppercase tracking-[0.2em] mb-1">Station / ನಿಲ್ದಾಣ</span>
                  <h2 className="text-xl font-black tracking-tight">Select Station</h2>
                </div>
                <div className="flex gap-2">
                  <button onClick={() => navigateTo('login')} className="p-2 bg-white/10 rounded-full hover:bg-white/20 transition-all flex items-center gap-1">
                    <ChevronLeft size={16} />
                  </button>
                </div>
              </header>
              
              <main className="flex-1 bg-white rounded-t-[40px] p-6 space-y-4 shadow-inner">
                <div className="sticky top-0 bg-white/80 backdrop-blur-md pt-2 pb-4 z-10">
                  <div className="flex gap-2 items-center">
                    <div className="relative flex-1">
                      <Search className="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400" size={16} />
                      <input 
                        type="text" 
                        placeholder="Search stations..." 
                        value={searchTerm}
                        onChange={(e) => setSearchTerm(e.target.value)}
                        className="w-full bg-gray-50 border-2 border-gray-100 p-2 pl-10 pr-8 rounded-xl text-gray-800 placeholder:text-gray-400 focus:border-rail-blue outline-none font-bold text-xs"
                      />
                      {searchTerm && (
                        <button 
                          onClick={() => setSearchTerm('')}
                          className="absolute right-2 top-1/2 -translate-y-1/2 text-gray-400 hover:text-rail-blue"
                        >
                          <X size={14} />
                        </button>
                      )}
                    </div>
                    <button 
                      onClick={toggleListening}
                      className={`p-2.5 rounded-xl transition-all relative ${isListening ? 'bg-red-500 text-white' : 'bg-gray-100 text-rail-blue'}`}
                    >
                      {isListening ? <MicOff size={18} /> : <Mic size={18} />}
                    </button>
                  </div>
                  {searchTerm && !isListening && (
                    <p className="text-[9px] text-rail-blue font-bold uppercase mt-2 px-1">
                      Results for: <span className="text-rail-yellow bg-rail-blue px-1 rounded">{searchTerm}</span>
                    </p>
                  )}
                  {isListening && (
                    <motion.p 
                      initial={{ opacity: 0 }}
                      animate={{ opacity: 1 }}
                      className="text-[9px] text-red-500 font-bold uppercase tracking-widest text-center mt-2 animate-pulse"
                    >
                      Listening / ಆಲಿಸುತ್ತಿದೆ...
                    </motion.p>
                  )}
                </div>
                
                <div className="grid gap-3">
                  {STATIONS.filter(s => 
                    s.name.toLowerCase().includes(searchTerm.toLowerCase()) || 
                    s.kannada.includes(searchTerm)
                  ).map(station => (
                    <button
                      key={station.id}
                      onClick={() => navigateTo('station-view', station)}
                      className="group flex items-center p-4 bg-gray-50 rounded-[28px] border-2 border-transparent hover:border-rail-blue hover:bg-white transition-all text-left"
                    >
                      <div className="p-2.5 bg-white rounded-xl shadow-sm text-rail-blue group-hover:bg-rail-blue group-hover:text-white transition-colors">
                        <MapPin size={20} />
                      </div>
                      <div className="ml-3">
                        <h3 className="text-base font-black text-rail-blue leading-tight">{station.name}</h3>
                        <p className="text-[11px] font-bold text-gray-500">{station.kannada}</p>
                      </div>
                      <ChevronRight className="ml-auto text-gray-300 group-hover:text-rail-blue transition-colors" size={20} />
                    </button>
                  ))}
                </div>
              </main>
            </motion.div>
          )}

          {currentView === 'station-view' && selectedStation && (
            <motion.div 
              key="station"
              initial={{ x: 300, opacity: 0 }}
              animate={{ x: 0, opacity: 1 }}
              exit={{ x: -300, opacity: 0 }}
              className="min-h-full flex flex-col bg-rail-blue"
            >
              <header className="p-6 pb-8 flex items-center text-white">
                <button 
                  onClick={() => navigateTo('home')}
                  className="p-2 bg-white/10 rounded-xl hover:bg-white/20 transition-all mr-3"
                >
                  <ChevronLeft size={20} />
                </button>
                <div>
                  <h2 className="text-lg font-black tracking-tight leading-none">{selectedStation.kannada}</h2>
                  <span className="text-[8px] opacity-70 font-black uppercase tracking-[0.2em]">{selectedStation.name}</span>
                </div>
              </header>

              <main className="flex-1 bg-white rounded-t-[40px] p-6 space-y-6 shadow-inner">
                <div className="sticky top-0 bg-white/80 backdrop-blur-md pt-2 pb-4 z-10 space-y-3">
                  <div className="flex gap-2 items-center">
                    <div className="relative flex-1">
                      <Search className="absolute left-3 top-1/2 -translate-y-1/2 text-gray-400" size={14} />
                      <input 
                        type="text" 
                        placeholder="Search trains..." 
                        value={searchTerm}
                        onChange={(e) => setSearchTerm(e.target.value)}
                        className="w-full bg-gray-50 border-2 border-gray-100 p-2 pl-9 pr-7 rounded-xl text-gray-800 placeholder:text-gray-400 focus:border-rail-blue outline-none font-bold text-[10px]"
                      />
                    </div>
                    <button 
                      onClick={toggleListening}
                      className={`p-2 rounded-xl transition-all relative ${isListening ? 'bg-red-500 text-white' : 'bg-gray-100 text-rail-blue'}`}
                    >
                      <Mic size={14} />
                    </button>
                  </div>
                  <h3 className="text-[10px] font-black text-gray-400 uppercase tracking-widest pl-1">Next Trains</h3>

                  <div className="space-y-4">
                    {TRAINS.filter(t => 
                      t.name.toLowerCase().includes(searchTerm.toLowerCase()) || 
                      t.number.includes(searchTerm) ||
                      t.kannadaName.includes(searchTerm)
                    ).map(train => (
                      <TrainSummary key={train.number} train={train} onAnnounce={() => announceTrain(train)} />
                    ))}
                  </div>
                </div>
              </main>
            </motion.div>
          )}
        </AnimatePresence>
      </div>
      <div className="android-home-bar"></div>
    </div>
  );
}

function TrainSummary({ train, onAnnounce }: { train: typeof TRAINS[0], onAnnounce: () => void }) {
  const [showLayout, setShowLayout] = useState(false);

  return (
    <div className="bg-white rounded-[32px] border-2 border-gray-100 p-6 space-y-4 shadow-sm">
      <div className="flex justify-between items-start">
        <div className="space-y-1">
          <h3 className="text-xl font-black text-rail-blue leading-tight">{train.kannadaName}</h3>
          <p className="text-sm font-bold text-slate-400 uppercase tracking-wider">{train.number} | PF: {train.platform}</p>
        </div>
        <div className="text-right">
          <p className="text-lg font-black text-rail-blue">{train.time}</p>
          <span className="inline-block px-2 py-0.5 bg-green-100 text-green-700 text-[10px] font-black rounded-full uppercase">
            {train.status}
          </span>
        </div>
      </div>

      <div className="flex gap-2">
        <button 
          onClick={() => setShowLayout(!showLayout)}
          className={`flex-1 flex items-center justify-center gap-2 p-3 rounded-2xl font-black text-[10px] uppercase transition-all ${showLayout ? 'bg-rail-blue text-white' : 'bg-gray-100 text-rail-blue hover:bg-gray-200'}`}
        >
          <LayoutGrid size={16} />
          Layout / ಲೇಔಟ್
        </button>
        <button 
          onClick={onAnnounce}
          className="flex-1 flex items-center justify-center gap-2 p-3 bg-rail-yellow text-rail-blue rounded-2xl font-black text-[10px] uppercase shadow-md active:scale-95 transition-all"
        >
          <Volume2 size={16} />
          Assist
        </button>
      </div>

      {showLayout && (
        <motion.div 
          initial={{ height: 0, opacity: 0 }}
          animate={{ height: 'auto', opacity: 1 }}
          className="overflow-x-auto pb-2 scrollbar-hide"
        >
          <div className="flex gap-1.5 min-w-max p-1">
            {train.coaches.map((coach, idx) => {
              const prefix = coach.match(/[A-Z]+/)?.[0] || 'G';
              const config = COACH_TYPES[prefix] || COACH_TYPES[coach] || { name: 'Gen', color: '#444' };
              return (
                <div 
                  key={idx}
                  className="flex flex-col items-center gap-1"
                >
                  <div 
                    className="w-11 h-7 rounded-md shadow-sm border border-black/5 flex items-center justify-center text-[10px] font-black text-white"
                    style={{ backgroundColor: config.color }}
                  >
                    {coach}
                  </div>
                  <span className="text-[8px] font-bold text-gray-400 uppercase">{config.name}</span>
                </div>
              );
            })}
          </div>
        </motion.div>
      )}
    </div>
  );
}
