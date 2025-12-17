
import { useState } from "react";

export default function TaskForm() {

    const [title,setTitle] = useState("");
    const [description,setDescription] = useState("");

    function handleSubmit(e){
          e.preventDefault(); 

        fetch("http://localhost:9090/api/tasks",{
            method: "POST",
            headers:{"Content-Type":"application/json"},
            body:JSON.stringify({title,description})
        })
        .then(()=>{
            alert("Task Created");
            setTitle("");
            setDescription("");
        });
    }

    return (

        <form onSubmit={handleSubmit}>
            <h2>Create Task</h2>

            <input placeholder="title"
                    value={title}
                    onChange={(e)=>setTitle(e.target.value)}/>
                    <br/><br/>

            <textarea placeholder="description"
                      value={description}
                      onChange={(e)=>setDescription(e.target.value)}></textarea> <br/><br/>

            <button type="submit">Add Task</button>

        </form>


    );
}