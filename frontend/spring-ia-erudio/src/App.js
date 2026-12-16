import './App.css';
import { useState } from 'react';
import FalarComIa from './pages/chat/FalarComIa';
import GerarReceitas from './pages/receitas/GerarReceitas';
import GerarImagens from './pages/imagem/GerarImagens';


function App() {

  const [activeTab, setActiveTab] = useState('ask-ai')

  const handleTabChange = (tab) => {
    setActiveTab(tab)
  }
  return (
    <div className="App">
      <button 
      className={activeTab === 'ask-ai' ? 'active' : ''}
      onClick={()=> handleTabChange('ask-ai')}>
        Fale com IA</button>
      <button 
      className={activeTab === 'criar-receita' ? 'active' : ''}
      onClick={()=> handleTabChange('criar-receita')}>
        Gerar Receitas</button>
      <button 
      className={activeTab === 'gerador-imagem' ? 'active' : ''}
      onClick={()=> handleTabChange('gerador-imagem')}>
        Gerar Imagens
        </button>
        <div>
          {activeTab === 'ask-ai' && <FalarComIa />}
          {activeTab === 'criar-receita' && <GerarReceitas />}
          {activeTab === 'gerador-imagem' && <GerarImagens />}
        </div>
    </div>
  );
}

export default App;
