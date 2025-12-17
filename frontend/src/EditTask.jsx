

import { useParams } from "react-router-dom";
import { useState,useEffect } from "react";

export default function EditTask(){

    const {id} =useParams();
    const [title,setTitle] = useState("");
    const [description,setDescription] =useState("");

    useEffect(()=>{
        fetch(`http://localhost:9090/api/tasks/${id}`)
        .then(res=>res.json())
        .then(task=>{
            setTitle(task.title);
            setDescription(task.description);
        } );
    },[id]);


    function updateTask(e){
        e.preventDefault();

        fetch(`http://localhost:9090/api/tasks/${id}`,{
            method:"PUT",
            headers:{"Content-Type":"application/json"},
            body:JSON.stringify({title,description})
        })
        .then(()=>{
            alert("Task Updated");
        })
    }

    return (

        <form onSubmit={updateTask}>
            
            <h2>EDIT TASK</h2>

            <input value={title} onChange={e=>setTitle(e.target.value)}/>

            <textarea value={description} onChange={e=>setDescription(e.target.value)}/>

            <br/> <br/>

            <button type="submit"> UPDATE </button>
        </form>

    );


}
