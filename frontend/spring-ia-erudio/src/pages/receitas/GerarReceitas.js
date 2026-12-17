import React,{useState} from "react";
import api from "../../services/api";
import ReactMarkdown from "react-markdown";

function GerarReceitas() {
  const[ingredientes, setIngredientes] = useState('');
  const[culinaria, setCulinaria] = useState('Qualquer culinária');
  const[restricaoDieta, setRestricaoDieta] = useState('');

  const[receitas, setReceitas] = useState('');

  const criarReceita = async () => {
    try{
          const response = await api.get(`criar-receita`,{
            params:{ingredientes,culinaria,restricaoDieta}
          })
          const data = await response.data;
          console.log(data);
          setReceitas(data);
      } catch (error) {
        console.log("Erro ao criar receita:", error);
      }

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

      <button onClick={criarReceita}>Gerar</button>
      <div className="output">
        <ReactMarkdown>{receitas}</ReactMarkdown>
      </div>
    </div>
  );
}
export default GerarReceitas;