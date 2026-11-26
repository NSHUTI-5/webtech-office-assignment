import React from 'react';
import './App.css';
import { Routes, Route } from 'react-router-dom';

import Libralyheader from './components/Libralyheader';
import Office from './components/Office';
import LibralyLogin from './components/LibralyLogin';
import LibralyMain from './components/LibralyMain';
import LibralySignup from './components/LibralySignup'; 

function App() {
  return (
    <div>
      <Libralyheader />
      
      <Routes>
        <Route path="/" element={<LibralyLogin />} />
        <Route path="/office" element={<Office />} />
        <Route path="/main" element={<LibralyMain />} />
        <Route path="/signup" element={<LibralySignup />} /> 
      </Routes>
    </div>
  );
}

export default App;