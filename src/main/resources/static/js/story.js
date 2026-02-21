/**
	2. 스토리 페이지
	(1) 스토리 로드하기
	(2) 스토리 스크롤 페이징하기
	(3) 좋아요, 안좋아요
	(4) 댓글쓰기
	(5) 댓글삭제
 */

// (0) 현재 로그인한 사용자 아이디
let principalId = $("#principalId").val();
// console.log(principalId);

// (1) 스토리 로드하기
let page = 0;
function storyLoad() {
	$.ajax({
		url: `/api/image?page=${page}`,
		// url: `/api/image`,
		dataType: "json"
	}).done(res => {
		console.log(res);
		// Page로 받으므로 page안의 content까지 기입
		res.data.content.forEach((image) => {
			let storyItem = getStoryItem(image);
			$("#storyList").append(storyItem);
		});
	}).fail(error => {
		console.log("오류", error);
	});
}
storyLoad();

function getStoryItem(image) {
	// onerror : 사진이 없을 때 기본 이미지
	let item = `<div class="story-list__item">
	<div class="sl__item__header">
		<div>
			<img class="profile-image" src="/upload/${image.user.profileImageUrl}"
				onerror="this.src='/images/person.jpeg'" />
		</div>
		<div>${image.user.username}</div>
	</div>

	<div class="sl__item__img">
		<img src="/upload/${image.postImageUrl}" />
	</div>

	<div class="sl__item__contents">
		<div class="sl__item__contents__icon">

			<button>`;

	if (image.likeState) {
		item += `
				<i class="fas fa-heart active" id="storyLikeIcon-${image.id}" onclick="toggleLike(${image.id})"></i>
		`;
	} else {
		item += `
				<i class="far fa-heart" id="storyLikeIcon-${image.id}" onclick="toggleLike(${image.id})"></i>
		`;
	}

	item += `	
			</button>
		</div>

		<span class="like"><b id="storyLikeCount-${image.id}">${image.likeCount} </b>likes</span>

		<div class="sl__item__contents__content">
			<p>${image.caption}</p>
		</div>

		<div id="storyCommentList-${image.id}">`;


		image.comments.forEach((comment) => {
			item += `
			<div class="sl__item__contents__comment" id="storyCommentItem-${comment.id}">
				<p>
					<b>${comment.user.username} :</b> ${comment.content}
				</p>`;

			if (principalId == comment.user.id) {
				item += `
				<button onClick="deleteComment(${comment.id})">
					<i class="fas fa-times"></i>
				</button>
				`
			}

			item += `
			</div>`
		});

		item += `
		</div>

		<div class="sl__item__input">
			<input type="text" placeholder="댓글 달기..." id="storyCommentInput-${image.id}" />
			<button type="button" onClick="addComment(${image.id})">게시</button>
		</div>

	</div>
</div>
`
	return item;
}

// (2) 스토리 스크롤 페이징하기
$(window).scroll(() => {
	// console.log("윈도우 scrollTop", $(window).scrollTop());
	// console.log("문서의 높이", $(document).height());
	// console.log("윈도우 높이", $(window).height());

	let checkNum = $(window).scrollTop() - ($(document).height() - $(window).height())
	// console.log("checkNum", checkNum);
	if (checkNum < 1 && checkNum > -1) {
		page++;
		storyLoad();
	}
});


// (3) 좋아요, 안좋아요
function toggleLike(imageId) {
	let likeIcon = $(`#storyLikeIcon-${imageId}`);

	if (likeIcon.hasClass("far")) { // 좋아요 하겟다
		$.ajax({
			type: "post",
			url: `/api/image/${imageId}/likes`,
			dataType: "json"
		}).done(res => {

			let likecountStr = $(`#storyLikeCount-${imageId}`).text();
			let likeCount = Number(likecountStr) + 1;
			$(`#storyLikeCount-${imageId}`).text(likeCount);
			console.log("좋아요 카운트 증가", likeCount);

			likeIcon.addClass("fas");
			likeIcon.addClass("active");
			likeIcon.removeClass("far");
		}).fail(error => {
			console.log("좋아요 오류", error)
		});

	} else { // 좋아요 취소 하겠다
		$.ajax({
			type: "delete",
			url: `/api/image/${imageId}/likes`,
			dataType: "json"
		}).done(res => {

			let likecountStr = $(`#storyLikeCount-${imageId}`).text();
			let likeCount = Number(likecountStr) - 1;
			$(`#storyLikeCount-${imageId}`).text(likeCount);

			likeIcon.removeClass("fas");
			likeIcon.removeClass("active");
			likeIcon.addClass("far");
		}).fail(error => {
			console.log("좋아요 취소 오류", error)
		});

	}
}

// (4) 댓글쓰기
function addComment(imageId) {

	let commentInput = $(`#storyCommentInput-${imageId}`);
	let commentList = $(`#storyCommentList-${imageId}`);

	// 데이터가 2건 -> DTO 필요
	let data = {
		content: commentInput.val(),
		imageId: imageId
	}

	// 자바 스크립트 오브젝트
	// console.log(data);
	// JSON 데이터
	// console.log(JSON.stringify(data));

	if (data.content === "") {
		alert("댓글을 작성해주세요!");
		return;
	}

	$.ajax({
		type: "post",
		url: "/api/comment",
		data: JSON.stringify(data),
		contentType: "application/json; charset=utf-8",
		dataType: "json"
	}).done(res => {
		// console.log("댓글 작성 성공", res);

		let comment = res.data;

		// 어차피 내가 작성한 댓글이니까, 체크할 필요 없음
		let content = `
		<div class="sl__item__contents__comment" id="storyCommentItem-${comment.id}"> 
		  <p>
			<b>${comment.user.username} :</b>
			${comment.content}
		  </p>
		  <button onClick="deleteComment(${comment.id})"><i class="fas fa-times"></i></button>
		</div>
		`;
		// append : 뒤(아래)에 넣음
		// prepend : 앞(위)에 넣음
		commentList.prepend(content);
	}).fail(error => {
		console.log("댓글 작성 실패", error.responseJson.data.content);
		alert(error.responseJson.data.content);
	});

	// input 필드를 깨끗하게 비워줌
	commentInput.val("");
}

// (5) 댓글 삭제
function deleteComment(commentId) {
	$.ajax({
		type: "delete",
		url: `/api/comment/${commentId}`,
		dataType: "json"
	}).done(res => {
		console.log("댓글 삭제 성공", res);
		$(`#storyCommentItem-${commentId}`).remove();
	}).fail(error => {
		console.log("댓글 삭제 실패", error);
	});
}







