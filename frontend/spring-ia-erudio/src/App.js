import './App.css';
import { useState } from 'react';

function App() {

  const [activeTab, setActiveTab] = useState('ask-ai')

  const handleTabChange = (tab) => {
    setActiveTab(tab)
  }
  return (
    <div className="App">
      <button 
      onClick={()=> handleTabChange('ask-ai')}>
        Fale com IA</button>
      <button 
      onClick={()=> handleTabChange('criar-receita')}>
        Gerar Receitas</button>
      <button 
      onClick={()=> handleTabChange('gerador-imagem')}>
        Gerar Imagens
        </button>
        <div>
          {activeTab === 'ask-ai' && <h2>Fale com IA</h2>}
          {activeTab === 'criar-receita' && <h2>Gerar Receitas</h2>}
          {activeTab === 'gerador-imagem' && <h2>Gerar Imagens</h2>}
        </div>
    </div>
  );
}

export default App;
