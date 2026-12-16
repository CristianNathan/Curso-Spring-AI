import './App.css';
import { useState } from 'react';

function App() {

  const [activeTab, setActiveTab] = useState('ask-ai')

  const handleTabChange = (tab) => {
    alert(tab)
    setActiveTab(tab)
  }
  return (
    <div className="App">
      <button onClick={()=> handleTabChange('ask-ai')}>Fale com IA</button>
      <button onClick={()=> handleTabChange('criar-receita')}>Gerar Receitas</button>
      <button onClick={()=> handleTabChange('gerador-imagem')}>Gerar Imagens</button>
    </div>
  );
}

export default App;
