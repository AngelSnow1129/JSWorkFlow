@file:Suppress("unused", "MemberVisibilityCanBePrivate")

package com.tencent.aipinyin.core.ui.inflater

import android.content.Context
import android.os.Build
import android.util.AttributeSet
import android.util.Log
import android.view.InflateException
import android.view.View
import android.view.ViewGroup
import android.widget.Space
import com.tencent.aipinyin.annotation.ScriptInterface
import com.tencent.aipinyin.app.GlobalAppContext
import com.tencent.aipinyin.core.automator.filter.ClassNameFilter
import com.tencent.aipinyin.core.ui.inflater.inflaters.BaseViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsActionMenuViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsAppBarLayoutInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsButtonInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsCalendarViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsCanvasViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsCardViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsCheckBoxInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsCheckedTextViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsChronometerInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsConsoleViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsDatePickerInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsDrawerLayoutInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsEditTextInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsFloatingActionButtonInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsFrameLayoutInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsGridViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsImageButtonInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsImageSwitcherInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsImageViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsLinearLayoutInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsListViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsNumberPickerInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsProgressBarInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsQuickContactBadgeInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsRadioButtonInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsRadioGroupInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsRatingBarInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsRelativeLayoutInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsScrollViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsSearchViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsSeekBarInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsSpinnerInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsSwitchInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsTabLayoutInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsTextClockInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsTextSwitcherInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsTextViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsTextViewLegacyInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsTimePickerInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsToggleButtonInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsToolbarInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsVideoViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsViewFlipperInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsViewPagerInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsViewSwitcherInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.JsWebViewInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.SpaceInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.ViewGroupInflater
import com.tencent.aipinyin.core.ui.inflater.inflaters.ViewInflater
import com.tencent.aipinyin.core.ui.inflater.util.Res
import com.tencent.aipinyin.core.ui.widget.JsActionMenuView
import com.tencent.aipinyin.core.ui.widget.JsAppBarLayout
import com.tencent.aipinyin.core.ui.widget.JsButton
import com.tencent.aipinyin.core.ui.widget.JsCalendarView
import com.tencent.aipinyin.core.ui.widget.JsCanvasView
import com.tencent.aipinyin.core.ui.widget.JsCardView
import com.tencent.aipinyin.core.ui.widget.JsCheckBox
import com.tencent.aipinyin.core.ui.widget.JsCheckedTextView
import com.tencent.aipinyin.core.ui.widget.JsChronometer
import com.tencent.aipinyin.core.ui.widget.JsConsoleView
import com.tencent.aipinyin.core.ui.widget.JsDatePicker
import com.tencent.aipinyin.core.ui.widget.JsDrawerLayout
import com.tencent.aipinyin.core.ui.widget.JsEditText
import com.tencent.aipinyin.core.ui.widget.JsFloatingActionButton
import com.tencent.aipinyin.core.ui.widget.JsFrameLayout
import com.tencent.aipinyin.core.ui.widget.JsGridView
import com.tencent.aipinyin.core.ui.widget.JsImageButton
import com.tencent.aipinyin.core.ui.widget.JsImageSwitcher
import com.tencent.aipinyin.core.ui.widget.JsImageView
import com.tencent.aipinyin.core.ui.widget.JsLinearLayout
import com.tencent.aipinyin.core.ui.widget.JsListView
import com.tencent.aipinyin.core.ui.widget.JsNumberPicker
import com.tencent.aipinyin.core.ui.widget.JsProgressBar
import com.tencent.aipinyin.core.ui.widget.JsQuickContactBadge
import com.tencent.aipinyin.core.ui.widget.JsRadioButton
import com.tencent.aipinyin.core.ui.widget.JsRadioGroup
import com.tencent.aipinyin.core.ui.widget.JsRatingBar
import com.tencent.aipinyin.core.ui.widget.JsRelativeLayout
import com.tencent.aipinyin.core.ui.widget.JsScrollView
import com.tencent.aipinyin.core.ui.widget.JsSearchView
import com.tencent.aipinyin.core.ui.widget.JsSeekBar
import com.tencent.aipinyin.core.ui.widget.JsSpinner
import com.tencent.aipinyin.core.ui.widget.JsSwitch
import com.tencent.aipinyin.core.ui.widget.JsTabLayout
import com.tencent.aipinyin.core.ui.widget.JsTextClock
import com.tencent.aipinyin.core.ui.widget.JsTextSwitcher
import com.tencent.aipinyin.core.ui.widget.JsTextView
import com.tencent.aipinyin.core.ui.widget.JsTextViewLegacy
import com.tencent.aipinyin.core.ui.widget.JsTimePicker
import com.tencent.aipinyin.core.ui.widget.JsToggleButton
import com.tencent.aipinyin.core.ui.widget.JsToolbar
import com.tencent.aipinyin.core.ui.widget.JsVideoView
import com.tencent.aipinyin.core.ui.widget.JsViewFlipper
import com.tencent.aipinyin.core.ui.widget.JsViewPager
import com.tencent.aipinyin.core.ui.widget.JsViewSwitcher
import com.tencent.aipinyin.core.ui.widget.JsWebView
import com.tencent.aipinyin.core.ui.xml.XmlConverter
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.runtime.exception.WrappedRuntimeException
import com.tencent.aipinyin.R
import org.w3c.dom.Node
import java.io.ByteArrayInputStream
import javax.xml.parsers.DocumentBuilderFactory

open class DynamicLayoutInflater {

    private var mViewAttrSetters: MutableMap<String, ViewInflater<*>> = HashMap()
    private var mViewCreators: MutableMap<String, ViewCreator<*>> = HashMap()

    internal var privateContext: Context? = null

    @get:ScriptInterface
    @set:ScriptInterface
    var layoutInflaterDelegate: LayoutInflaterDelegate = LayoutInflaterDelegate.NO_OP

    var context: Context
        get() = privateContext ?: GlobalAppContext.get()
        set(value) {
            privateContext = value
        }

    val resourceParser: ResourceParser
    var inflateFlags = 0

    constructor(resourceParser: ResourceParser, scriptRuntime: ScriptRuntime) {
        this.resourceParser = resourceParser
        registerViewAttrSetters(scriptRuntime)
    }

    constructor(inflater: DynamicLayoutInflater) {
        resourceParser = inflater.resourceParser
        context = inflater.context
        mViewAttrSetters = HashMap(inflater.mViewAttrSetters)
        mViewCreators = HashMap(inflater.mViewCreators)
    }

    protected fun registerViewAttrSetters(scriptRuntime: ScriptRuntime) {
        registerViewAttrSetter(JsActionMenuView::class.java, JsActionMenuViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsAppBarLayout::class.java, JsAppBarLayoutInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsButton::class.java, JsButtonInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsCanvasView::class.java, JsCanvasViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsCardView::class.java, JsCardViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsCalendarView::class.java, JsCalendarViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsCheckBox::class.java, JsCheckBoxInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsCheckedTextView::class.java, JsCheckedTextViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsChronometer::class.java, JsChronometerInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsConsoleView::class.java, JsConsoleViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsDatePicker::class.java, JsDatePickerInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsDrawerLayout::class.java, JsDrawerLayoutInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsEditText::class.java, JsEditTextInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsFloatingActionButton::class.java, JsFloatingActionButtonInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsFrameLayout::class.java, JsFrameLayoutInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsGridView::class.java, JsGridViewInflater<JsGridView>(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsImageButton::class.java, JsImageButtonInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsImageView::class.java, JsImageViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsImageSwitcher::class.java, JsImageSwitcherInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsLinearLayout::class.java, JsLinearLayoutInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsListView::class.java, JsListViewInflater<JsListView>(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsNumberPicker::class.java, JsNumberPickerInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsProgressBar::class.java, JsProgressBarInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsQuickContactBadge::class.java, JsQuickContactBadgeInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsRadioButton::class.java, JsRadioButtonInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsRadioGroup::class.java, JsRadioGroupInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsRatingBar::class.java, JsRatingBarInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsRelativeLayout::class.java, JsRelativeLayoutInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsScrollView::class.java, JsScrollViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsSearchView::class.java, JsSearchViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsSeekBar::class.java, JsSeekBarInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsSpinner::class.java, JsSpinnerInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsSwitch::class.java, JsSwitchInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsTabLayout::class.java, JsTabLayoutInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsTextClock::class.java, JsTextClockInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsTextSwitcher::class.java, JsTextSwitcherInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsTimePicker::class.java, JsTimePickerInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsToggleButton::class.java, JsToggleButtonInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsToolbar::class.java, JsToolbarInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsVideoView::class.java, JsVideoViewInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsViewFlipper::class.java, JsViewFlipperInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsViewPager::class.java, JsViewPagerInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsViewSwitcher::class.java, JsViewSwitcherInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(JsWebView::class.java, JsWebViewInflater(scriptRuntime, resourceParser))

        when (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            true -> registerViewAttrSetter(JsTextViewLegacy::class.java, JsTextViewLegacyInflater(scriptRuntime, resourceParser))
            else -> registerViewAttrSetter(JsTextView::class.java, JsTextViewInflater(scriptRuntime, resourceParser))
        }

        // TODO by SuperMonster003 on Jun 8, 2023.
        //  ! Support Android XML like menu, shape, paths and so forth.
        //  ! Not easy as expected.
        //  ! zh-CN:
        //  ! 支持安卓 XML (如 menu, shape, paths 等).
        //  ! 并不像预期的那么容易.

        // registerViewAttrSetter("menu", JsMenuInflater(resourceParser))

        registerViewAttrSetter(Space::class.java, SpaceInflater(scriptRuntime, resourceParser))
        registerViewAttrSetter(ViewGroup::class.java, ViewGroupInflater<ViewGroup>(scriptRuntime, resourceParser))
        registerViewAttrSetter(View::class.java, BaseViewInflater<View>(scriptRuntime, resourceParser))
    }

    fun registerViewAttrSetter(clazz: Class<*>, inflater: ViewInflater<*>) {
        registerViewAttrSetter(clazz.name, inflater)
    }

    fun registerViewAttrSetter(className: String, inflater: ViewInflater<*>) {
        mViewAttrSetters[className] = inflater
        inflater.getCreator()?.let { mViewCreators[className] = it }
    }

    @JvmOverloads
    fun inflate(xml: String, parent: ViewGroup? = null, attachToParent: Boolean = parent != null): View {
        val context = newInflateContext()
        return inflate(context, xml, parent, attachToParent)
    }

    fun inflate(context: InflateContext, xml: String, parent: ViewGroup?, attachToParent: Boolean): View {
        layoutInflaterDelegate.beforeInflation(context, xml, parent)?.let { return it }
        val niceXml = convertXml(context, xml)
        return layoutInflaterDelegate.afterInflation(context, doInflation(context, niceXml, parent, attachToParent), niceXml, parent)
    }

    fun newInflateContext() = InflateContext()

    protected fun doInflation(context: InflateContext, xml: String, parent: ViewGroup?, attachToParent: Boolean): View {
        return try {
            val dbf = DocumentBuilderFactory.newInstance().apply {
                isNamespaceAware = true
            }
            val db = dbf.newDocumentBuilder()
            val document = db.parse(ByteArrayInputStream(xml.toByteArray()))
            inflate(context, document.documentElement, parent, attachToParent)
        } catch (e: Exception) {
            throw InflateException(e)
        }
    }

    protected fun convertXml(context: InflateContext?, xml: String?): String {
        return layoutInflaterDelegate.beforeConvertXml(context, xml) ?: try {
            layoutInflaterDelegate.afterConvertXml(context, XmlConverter.convertToAndroidLayout(xml))
        } catch (e: Exception) {
            throw InflateException(e)
        }
    }

    fun inflate(context: InflateContext, node: Node, parent: ViewGroup?, attachToParent: Boolean): View {
        val view = doInflation(context, node, parent, attachToParent)
        (view as? ShouldCallOnFinishInflate)?.onFinishDynamicInflate()
        return view
    }

    protected fun doInflation(context: InflateContext, node: Node, parent: ViewGroup?, attachToParent: Boolean): View {
        var view = layoutInflaterDelegate.beforeInflateView(context, node, parent, attachToParent)
        if (view != null) {
            return view
        }
        val attrs = getAttributesMap(node)
        view = doCreateView(context, node, node.nodeName, parent, attrs)
        if (view is EmptyView) {
            return view
        }
        if (parent != null) {
            parent.addView(view) // have to add to parent to generate layout params
            if (!attachToParent) {
                parent.removeView(view)
            }
        }
        val inflater = applyAttributes(context, view, attrs, parent)
        if (view is ViewGroup && node.hasChildNodes()) {
            inflateChildren(context, inflater, node, view)
            if (inflater is ViewGroupInflater<*>) {
                @Suppress("UNCHECKED_CAST")
                applyPendingAttributesOfChildren(context, inflater as ViewGroupInflater<ViewGroup>, view)
            }
        }
        return layoutInflaterDelegate.afterInflateView(context, view, node, parent, attachToParent)
    }

    protected fun applyPendingAttributesOfChildren(context: InflateContext, inflater: ViewGroupInflater<ViewGroup>, view: ViewGroup?) {
        if (!layoutInflaterDelegate.beforeApplyPendingAttributesOfChildren(context, inflater, view)) {
            view?.let { inflater.applyPendingAttributesOfChildren(it) }
            layoutInflaterDelegate.afterApplyPendingAttributesOfChildren(context, inflater, view)
        }
    }

    fun applyAttributes(context: InflateContext, view: View, attrs: HashMap<String, String>, parent: ViewGroup?): ViewInflater<View> {
        val inflater = getViewInflater(view)
        if (!layoutInflaterDelegate.beforeApplyAttributes(context, view, inflater, attrs, parent)) {
            applyAttributes(context, view, inflater, attrs, parent)
            layoutInflaterDelegate.afterApplyAttributes(context, view, inflater, attrs, parent)
        }
        return inflater
    }

    fun getViewInflater(view: View): ViewInflater<View> {
        var setter = mViewAttrSetters[view.javaClass.name]
        var c: Class<*> = view.javaClass
        while (setter == null && c != View::class.java) {
            c = c.superclass as Class<*>
            setter = mViewAttrSetters[c.name]
        }
        @Suppress("UNCHECKED_CAST")
        return setter as ViewInflater<View>
    }

    protected fun inflateChildren(context: InflateContext, inflater: ViewInflater<View>, node: Node, parent: ViewGroup?) {
        if (layoutInflaterDelegate.beforeInflateChildren(context, inflater, node, parent)) {
            return
        }
        if (inflater.inflateChildren(this, node, parent)) {
            return
        }
        inflateChildren(context, node, parent)
        layoutInflaterDelegate.afterInflateChildren(context, inflater, node, parent)
    }

    fun inflateChildren(context: InflateContext, node: Node, parent: ViewGroup?) {
        val nodeList = node.childNodes
        for (i in 0 until nodeList.length) {
            val currentNode = nodeList.item(i)
            if (currentNode.nodeType != Node.ELEMENT_NODE) {
                continue
            }
            inflate(context, currentNode, parent, true)
        }
    }

    protected fun doCreateView(context: InflateContext, node: Node?, viewName: String, parent: ViewGroup?, attrs: HashMap<String, String>): View {
        val view = layoutInflaterDelegate.beforeCreateView(context, node, viewName, parent)
        return view ?: layoutInflaterDelegate.afterCreateView(context, createViewForName(viewName, attrs, parent), node, viewName, parent)
    }

    fun createViewForName(name: String, attrs: HashMap<String, String>, parent: ViewGroup?): View {
        var niceName = name
        val androidWidgetPrefixBlacklist = listOf(
            "menu", "item", "shape", "paths", "set", "selector", "merge", "view",
        )
        return try {
            if (niceName == "View") {
                return View(context)
            }
            if (!niceName.contains(".") && !androidWidgetPrefixBlacklist.contains(niceName)) {
                niceName = ClassNameFilter.extendedClassNameMap[niceName] ?: "android.widget.$niceName"
            }
            val creator = mViewCreators[niceName]
            if (creator != null) {
                return creator.create(context, attrs, parent)
            }
            val clazz: Class<*> = runCatching { Class.forName(niceName) }.getOrElse {
                throw WrappedRuntimeException(context.getString(R.string.error_unknown_element_name, name))
            }
            val style = attrs["style"]
            if (style == null) {
                clazz.getConstructor(Context::class.java).newInstance(context) as View
            } else {
                val styleRes = Res.parseStyle(context, style)
                clazz.getConstructor(Context::class.java, AttributeSet::class.java, Int::class.javaPrimitiveType, Int::class.javaPrimitiveType).newInstance(context, null, 0, styleRes) as View
            }
        } catch (e: Exception) {
            throw InflateException(e)
        }
    }

    fun getAttributesMap(currentNode: Node): HashMap<String, String> {
        val attributeMap = currentNode.attributes
        val attributeCount = attributeMap.length
        val attributes = HashMap<String, String>(attributeCount)
        for (j in 0 until attributeCount) {
            val attr = attributeMap.item(j)
            val nodeName = attr.nodeName
            attributes[nodeName] = attr.nodeValue
        }
        return attributes
    }

    private fun applyAttributes(context: InflateContext, view: View, setter: ViewInflater<View>?, attrs: Map<String, String>, parent: ViewGroup?) {
        if (setter != null) {
            for ((key, value) in attrs) {
                val attr = key.split(":".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray()
                when (attr.size) {
                    1 -> applyAttribute(context, setter, view, null, attr[0], value, parent)
                    2 -> applyAttribute(context, setter, view, attr[0], attr[1], value, parent)
                    else -> throw InflateException("Illegal attr name: $key")
                }
            }
            setter.applyPendingAttributes(view, parent)
        } else {
            Log.e(LOG_TAG, "cannot set attributes for view: " + view.javaClass)
        }
    }

    protected fun applyAttribute(context: InflateContext, inflater: ViewInflater<View>, view: View, ns: String?, attrName: String, value: String, parent: ViewGroup?) {
        if (layoutInflaterDelegate.beforeApplyAttribute(context, inflater, view, ns, attrName, value, parent)) {
            return
        }
        val isDynamic = isDynamicValue(value)
        if (isDynamic && isIgnoresDynamicFlags || !isDynamic && isJustDynamicFlags) {
            return
        }
        inflater.setAttr(view, ns, attrName, value, parent)
        layoutInflaterDelegate.afterApplyAttribute(context, inflater, view, ns, attrName, value, parent)
    }

    private val isJustDynamicFlags: Boolean
        get() = inflateFlags == FLAG_JUST_DYNAMIC_ATTRS

    private val isIgnoresDynamicFlags: Boolean
        get() = inflateFlags == FLAG_IGNORES_DYNAMIC_ATTRS

    fun isDynamicValue(value: String): Boolean {
        val i = value.indexOf("{{")
        return i >= 0 && value.indexOf("}}", i + 1) >= 0
    }

    companion object {
        const val FLAG_DEFAULT = 0
        const val FLAG_IGNORES_DYNAMIC_ATTRS = 1
        const val FLAG_JUST_DYNAMIC_ATTRS = 2
        private const val LOG_TAG = "DynamicLayoutInflater"
    }
}