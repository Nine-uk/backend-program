const deleteBtn = document.querySelector('#delete-btn')

if (deleteBtn){
    deleteBtn.addEventListener('click', (e) => {
        const id = document.querySelector('#article-id').value;
        // Backend Server에 Delete 요청을 보낸다. /
        fetch(`/api/articles/${id}`, {method:'DELETE'}).then(
            res =>{
                alert('삭제가 완료되었습니다');
                location.replace('/articles');
            }
        );
    })
}