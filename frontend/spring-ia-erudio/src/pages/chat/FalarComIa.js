import React from "react";
import api from "../../services/api";
import { useState } from "react";
import ReactMarkdown from "react-markdown";

function FalarComIa() {

    const [prompt, setPrompt] = useState('');
    const [chatResponse, setChatResponse] = useState('');

    const askAI = async () => {

        try{
          const response = await api.get(`ask-ai-options`,{
            params:{prompt}
          })
          const data = await response.data;
          console.log(data);
          setChatResponse(data);
      } catch (error) {
        console.log("Erro ao se comunicar com a IA:", error);
      }

    };

  return (
    <div>
      <h2>Falar com IA</h2>
      <input
        type="text"
        value={prompt}
        onChange={(e) => setPrompt(e.target.value)}
        placeholder="Insira um prompt para IA"
      />
      <button onClick={askAI}>Falar com a IA</button>
      <div className="output">
        <ReactMarkdown>{chatResponse}</ReactMarkdown>
      </div>
    </div>  
  );
}
export default FalarComIa;