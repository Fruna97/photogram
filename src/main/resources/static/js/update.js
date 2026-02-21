// (1) 회원정보 수정
function update(userId, event) {
    // 폼태그 액션을 막기!
    event.preventDefault();
     
    // $ 로시작하는 문법은 제이쿼리임, 사용할 수 있는 이유는 header.jsp에 정의 해놨기 때문
    // form 태그의 id를 통해 serialize 하면 폼의 모든 input 값들이 data에 담김
    // profile.js처럼 FormData를 통해 보내면 되지 않느냐? 얘는 사진보내는게 아니라 FormData로 못만듦
    let data = $("#profileUpdate").serialize();
    
    // data를 던짐
    // ajax로 요청을 하면 파일이나 페이지로 응답을 하는게 아니라 데이터로 응답(API)해 줘야함
    $.ajax({
        type:"put", 
        url:`/api/user/${userId}`, 
        data: data, 
        // key1=value1&key2=value2&... 이러한 형식을 application/x-www-form-urlencoded 타입이라고 함
        contentType:"application/x-www-form-urlencoded; charset=utf-8",
        // 응답을 받을 때 데이터 타입을 알려줌
        dataType:"json"
    // 이 json 데이터를 res에 자바스크립트로 파싱해서 전달받음, res는 자바스크립트 오브젝트가 됨
    // HttpStatus 상태코드 200번대
    }).done(res=>{
        console.log("성공", res);
        location.href=`/user/${userId}`;
    // HttpStatus 상태코드 200번대 아닐 때
    }).fail(error=>{
        if (error.data == null) {
            alert(error.responseJSON.message);
        } else {
            alert(JSON.stringify(error.responseJSON.data));
        }
    });
}