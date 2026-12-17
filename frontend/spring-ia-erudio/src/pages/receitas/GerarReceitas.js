import React,{useState} from "react";
import api from "../../services/api";

function GerarReceitas() {
  const[ingredientes, setIngredientes] = useState('');
  const[culinaria, setCulinaria] = useState('Qualquer culinária');
  const[restricaoDieta, setRestricaoDieta] = useState('');

  const[receitas, setReceitas] = useState('');

  const askAI = async () => {

  }


  return (
    <div>
      <h2>Gerar Receitas</h2>
      <input
        type="text"
        value={ingredientes}
        onChange={(e) => setIngredientes(e.target.value)}
        placeholder="Insira os ingredientes"
      />

      <input
        type="text"
        value={culinaria}
        onChange={(e) => setCulinaria(e.target.value)}
        placeholder="Insira a culinária"
      />

      <input
        type="text"
        value={restricaoDieta}
        onChange={(e) => setRestricaoDieta(e.target.value)}
        placeholder="Insira a restrição de dieta"
      />

      <button onClick={askAI}>Falar com a IA</button>
      <div className="output">
        <p>{receitas}</p>
      </div>
    </div>
  );
}
export default GerarReceitas;