<template>
 <div class="page-detail-bd">
   <div class="question-banner">
     <img src="../../../../static/bg/helper.jpg">
   </div>
   <!--常见问题展示区域-->
   <div class="question-bd">
     <ul class="qa-list">
       <li>
         <div class="qa-title">
           <i class="arrow">
           </i>
           <div class="parent" v-for="(item,index) in Question_title_list" :key="item.id" @click="setClickByName(index)">
             <p>{{item.ParentValue}}</p>
             <div class="answer-wrap">
               <p v-show="item.showChildren" class="answer" answer>{{item.ChildrenValue}}</p>
               </div>
           </div>
         </div>
       </li>
     </ul>
   </div>
 </div>
</template>

<script>
export default {
  name: 'HelpQuestion',
  data () {
    return {
      Question_title_list: []
    }
  },
  mounted () {
    this.getHelpList()
  },
  methods: {
    setClickByName (id) {
      this.Question_title_list[id].showChildren = !this.Question_title_list[id].showChildren
    },
    getHelpList () {
      let questionType = '常见问题'
      return this.getRequest(`/help/api/admin/helpAll?questionType=${questionType}`).then(res => {
        if (res.data.message === '服务实例未启动') {
          this.Message({
            showClose: true,
            message: '服务实例未启动',
            type: 'error'
          })
        }
        if (res.data.data.code === 200) {
          res.data.data.data.forEach(e => {
            this.Question_title_list.push({
              id: e.id,
              ParentValue: e.questionListTitle,
              ChildrenValue: e.questionListAnswer,
              showChildren: false
            })
          })
        }
      })
    }
  }
}
</script>

<style lang="stylus" scoped>
  .page-detail-bd {
    width: 680px
    float: left
    padding: 40px 20px 0 20px
  }

  .question-bd .qa-list {
    margin-top: 48px
  }

  .question-bd .qa-list li {
    margin-bottom: 44px
    font-size: 14px
  }

  .question-bd .qa-list li .qa-title {
    margin-bottom: 20px
    cursor: pointer
  }

  .question-bd .qa-list li .qa-title .arrow {
    position: relative
    margin-right: 18px
    top: -10px
  }

  .question-bd .qa-list li .qa-title .parent {
    margin-bottom: 44px
    font-size: 16px
    color: #017bff
  }

  i {
    font-style: normal
    display: inline-block
  }

  .qa-list .answer {
    color: #666
    line-height: 25px
  }
</style>
